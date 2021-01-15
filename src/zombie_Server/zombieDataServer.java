package zombie_Server;

import org.jspace.ActualField;
import org.jspace.FormalField;
import org.jspace.RemoteSpace;
import org.jspace.Space;

import java.rmi.Remote;

public class zombieDataServer implements Runnable {
    private int maxZombies, zomTimer = 0,maxZombiesOnScreen = 10, zomCurrent, size, acc, id;
    private Zombie[] zombieData;
    private Space lobby;
    private int[][] playerData;
    private int[][][] bulletData;

    public zombieDataServer(Space lobby, int size, int acc, int id, int zomCurrent, int maxZombies, Zombie[] zombieData, int[][] playerData, int[][][] bulletData) {
        this.lobby = lobby;
        this.zomCurrent = zomCurrent;
        this.zombieData = zombieData;
        this.maxZombies = maxZombies;
        this.playerData = playerData;
        this.bulletData = bulletData;
        this.size = size;
        this.acc = acc;
        this.id = id;
    }



    @Override
    public void run() {
        while (true) {
            try {
                Object[] t = lobby.getp(new ActualField("spawnZombie"), new FormalField(Boolean.class));
                if (t != null ) {
                	for(int i =0; i<zombieData.length; i++) {
                		if(zombieData[i] ==null || !zombieData[i].getAlive()) {
                			zomCurrent=i;
                			break;
                		}
                	
                	}
                    if (zomCurrent < maxZombies && (boolean) t[1] && zomCurrent< maxZombiesOnScreen) {
                        spawnLock(zombieData, zomCurrent, size, acc, id, playerData, bulletData);
                        zombieData[zomCurrent].setZombieData(zombieData);
                        try {
                            lobby.put(0, "addZombie", zomCurrent, zombieData[zomCurrent].getX(), zombieData[zomCurrent].getY());
                            lobby.put(1, "addZombie", zomCurrent, zombieData[zomCurrent].getX(), zombieData[zomCurrent].getY());
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
  
                    }

                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    static void spawnLock(Zombie[] zombieData, int zomCurrent, int size, int acc, int id, int[][] playerData, int[][][] bulletData) {
        int spawnLoc = (int) (Math.random() * 4) + 1;
        if (spawnLoc == 1) {
            zombieData[zomCurrent] = new Zombie((int) (Math.random() * 980), 0, size, acc, id, playerData, bulletData, zomCurrent);
        } else if (spawnLoc == 2) {
            zombieData[zomCurrent] = new Zombie((int) (Math.random() * 980), (980 / 12 * 9), size, acc, id, playerData, bulletData, zomCurrent);
        } else if (spawnLoc == 3) {
            zombieData[zomCurrent] = new Zombie(0, (int) (Math.random() * (980 / 12 * 9)), size, acc, id, playerData, bulletData, zomCurrent);
        } else if (spawnLoc == 4) {
            zombieData[zomCurrent] = new Zombie(980, (int) (Math.random() * (980 / 12 * 9)), size, acc, id, playerData, bulletData, zomCurrent);
        }
    }
}
