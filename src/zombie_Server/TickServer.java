package zombie_Server;

import java.util.ArrayList;

import org.jspace.Space;

public class TickServer implements Runnable {

	private Space space;
	private int WIDTH = 980, HEIGHT = WIDTH / 12 * 9, zombieTimer = 0, maxHP, currentHP1=maxHP,currentHP2=maxHP;
	private int zombieKill = 0;
	private int spawnRato = 90;
	private final int MAX_FRAMESKIP = 5;
	private final int TICKS_PER_SECOND = 25;
	private final int SKIP_TICKS = 1000 / TICKS_PER_SECOND;
	private int[][] playerData;
	private Zombie[] zombieData;
	private boolean[][] playerD;
	private boolean p0Alive;
	private boolean p1Alive;
	private int[][][] bulletData;

	public TickServer(Space space, int[][] playerData, boolean[][] playerD, Zombie[] zombieData, int[][][] bulletData, int maxHP) {
		this.space = space;
		this.playerData = playerData;
		this.playerD = playerD;
		this.zombieData = zombieData;
		this.bulletData = bulletData;
		p0Alive = true;
		p1Alive = true;
		this.maxHP = maxHP;


	}

    @Override
    public void run() {
        double next_game_tick = System.currentTimeMillis();
        int loops;
        while (true) {
            int frames = 0;
            long timer = System.currentTimeMillis();
            long lastTime = System.nanoTime();
            double amountOfTicks = 30.0;
            double ns = 1000000000 / amountOfTicks;
            double delta = 0.0;
            long now = System.nanoTime();
            loops = 0;

            delta += (now - lastTime) / ns;
//            System.out.println((double)delta+"");
//            while (delta >= 1.0) {
            while (System.currentTimeMillis() > next_game_tick && loops < MAX_FRAMESKIP) {
                try {
//                    System.out.println("tick tock");
                    tick();
                    next_game_tick += SKIP_TICKS;
                    loops++;
                } catch (InterruptedException e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
                delta--;
            }
        }
    }

    public void tick() throws InterruptedException {
        for (int i = 0; i < 2; i++) {
            int newX = playerData[i][0] + playerData[i][2];
            int newY = playerData[i][1] + playerData[i][3];
            if (!(newX >= WIDTH - 32) && !(newX <= -5)) {
                playerData[i][0] = newX;
            }
            if (!(newY >= HEIGHT - 56) && !(newY <= -5)) {
                playerData[i][1] = newY;
            }
            if (playerData[i][5] > 0) {
                playerData[i][5]--;
            }
            if (playerData[i][4] == 0) {
				playerData[i][6] = 0;
			}
		}
		for (int i = 0; i < bulletData.length; i++) {
			for (int j = 0; j < bulletData[i].length; j++) {
				if (bulletData[i][j][4] > 0) {
					if (bulletData[i][j][0] < -20 || bulletData[i][j][0] > 980 || bulletData[i][j][1] < -20
							|| bulletData[i][j][1] > 980 / 12 * 9) {
						bulletData[i][j][4] = 0;
					}else if( bulletData[i][j][4] == 2) {
						bulletData[i][j][4] = 0;
					}
					bulletData[i][j][0] = bulletData[i][j][0] + bulletData[i][j][2];
					bulletData[i][j][1] = bulletData[i][j][1] + bulletData[i][j][3];
					space.put(0, i, j, "moveBullet", bulletData[i][j][0], bulletData[i][j][1], bulletData[i][j][4]);
					space.put(1, i, j, "moveBullet", bulletData[i][j][0], bulletData[i][j][1], bulletData[i][j][4]);
				}
			}
		}

		for (int i = 0; i < zombieData.length; i++) {
			if (zombieData[i] != null) {
				if (zombieData[i].getAlive()) {
					zombieData[i].move();
					if (zombieData[i].hitByBullet()) {
						zombieKill++;
						space.put(0, "remove", i);
						space.put(1, "remove", i);
					}
				}
				space.put(0, i, "moveZombie", zombieData[i].getX(), zombieData[i].getY());
				space.put(1, i, "moveZombie", zombieData[i].getX(), zombieData[i].getY());
			}
		}

		broadcast();
		if(spawnRato >= 1) {
			spawnRato = 1;
		}else{
			spawnRato = 90 - zombieKill;
		}
			
		if (zombieTimer == spawnRato) {
			space.put("spawnZombie", true);
			zombieTimer = 0;
		}
		zombieTimer++;
	}

    private void broadcast() throws InterruptedException {
        if (playerD[0][0] || playerD[0][1] || playerD[0][2] || playerD[0][3]) {
            space.put(0, 0, "move", playerData[0][0], playerData[0][1]);
            space.put(1, 0, "move", playerData[0][0], playerData[0][1]);

        }
        if (playerD[1][0] || playerD[1][1] || playerD[1][2] || playerD[1][3]) {
            space.put(0, 1, "move", playerData[1][0], playerData[1][1]);
            space.put(1, 1, "move", playerData[1][0], playerData[1][1]);
        }
        if(playerData[0][6] == 0 && p0Alive) {
        	p0Alive = false;
        	space.put("playerDied",0);
        	space.put("playerDied",0);
        }
        if(playerData[1][6] == 0 && p1Alive) {
        	p1Alive = false;
        	space.put("playerDied",1);
        	space.put("playerDied",1);
        }
		if (playerData[0][4] != currentHP1){
			currentHP1 = playerData[0][4];
			space.put("playerHealth",0,playerData[0][4]);
			space.put("playerHealth",0,playerData[0][4]);
		}
		if (playerData[1][4] != currentHP1){
			currentHP2 = playerData[1][4];
			space.put("playerHealth",1,playerData[1][4]);
			space.put("playerHealth",1,playerData[1][4]);
		}

	}
}
