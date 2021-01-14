package zombie_Server;

import org.jspace.ActualField;
import org.jspace.FormalField;
import org.jspace.RemoteSpace;
import org.jspace.Space;

import java.rmi.Remote;
import java.util.ArrayList;

public class zombieDataServer implements Runnable {
    private int maxZombies, zomTimer = 0,maxZombiesOnScreen = 10, size, acc, id;
    private ArrayList<Zombie> zombieData;
    private Space lobby;
    private int[][] playerData;
    private int[][][] bulletData;

    public zombieDataServer(Space lobby, int size, int acc, int id, int zomCurrent, int maxZombies, ArrayList<Zombie> zData, int[][] playerData, int[][][] bulletData) {
        this.lobby = lobby;
//        this.zomCurrent = zomCurrent;
        this.zombieData = zData;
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
                    if (zombieData.size() < maxZombies && (boolean) t[1] && zombieData.size()< maxZombiesOnScreen) {
                        spawnLock(zombieData, size, acc, id, playerData, bulletData);
                        zombieData.get(zombieData.size()-1).setZombieData(zombieData);
                        try {
                            lobby.put(0, "addZombie",zombieData.get(zombieData.size()-1).getX(), zombieData.get(zombieData.size()-1).getY());
                            lobby.put(1, "addZombie",zombieData.get(zombieData.size()-1).getX(), zombieData.get(zombieData.size()-1).getY());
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

    static void spawnLock(ArrayList<Zombie> zData, int size, int acc, int id, int[][] playerData, int[][][] bulletData) {
        int spawnLoc = (int) (Math.random() * 4) + 1;
        if (spawnLoc == 1) {
            zData.add(new Zombie((int) (Math.random() * 980), 0, size, acc, id, playerData, bulletData));
        } else if (spawnLoc == 2) {
            zData.add(new Zombie((int) (Math.random() * 980), (980 / 12 * 9), size, acc, id, playerData, bulletData));
        } else if (spawnLoc == 3) {
            zData.add(new Zombie(0, (int) (Math.random() * (980 / 12 * 9)), size, acc, id, playerData, bulletData));
        } else if (spawnLoc == 4) {
            zData.add(new Zombie(980, (int) (Math.random() * (980 / 12 * 9)), size, acc, id, playerData, bulletData));
        }
    }
}
