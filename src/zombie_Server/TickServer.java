package zombie_Server;

import java.util.ArrayList;

import org.jspace.Space;

public class TickServer implements Runnable {

	private Space space;
	private int WIDTH = 980, HEIGHT = WIDTH / 12 * 9, zombieTimer = 0, maxHP, currentHP1 = maxHP, currentHP2 = maxHP;;
	private final int MAX_FRAMESKIP = 5;
	private final int TICKS_PER_SECOND = 25;
	private final int SKIP_TICKS = 1000 / TICKS_PER_SECOND;
	private int[][] playerData;
	private Zombie[] zombieData;
	private boolean[][] playerD;
	private boolean p0Alive;
	private boolean p1Alive;
	private int[][][] bulletData;
	private Space playerSpace;
	private Space zombieSpace;
	private Space bulletSpace;

	public TickServer(Space space, Space playerSpace, Space zombieSpace, Space bulletSpace, int[][] playerData,
			boolean[][] playerD, Zombie[] zombieData, int[][][] bulletData, int maxHP) {
		this.space = space;
		this.playerSpace = playerSpace;
		this.zombieSpace = zombieSpace;
		this.bulletSpace = bulletSpace;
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
		new Thread(new PlayerTick(space, playerSpace, playerData, playerD)).start();
		new Thread(new ZombieTick(space, zombieSpace, zombieData)).start();
		new Thread(new BulletTick(space, bulletSpace, bulletData)).start();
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

		space.put("tick", "player");
		space.put("tick", "zombie");
		space.put("tick", "bullet");

		broadcast();
		if (zombieTimer == 3 * 30) {
			space.put("spawnZombie", true);
			zombieTimer = 0;
		}
		zombieTimer++;
	}

	private void broadcast() throws InterruptedException {

		if (playerData[0][6] == 0 && p0Alive) {
			p0Alive = false;
			space.put("playerDied", 0);
			space.put("playerDied", 0);
		}
		if (playerData[1][6] == 0 && p1Alive) {
			p1Alive = false;
			space.put("playerDied", 1);
			space.put("playerDied", 1);
		}
		if (playerData[0][4] != currentHP1) {
			currentHP1 = playerData[0][4];
			space.put("playerHealth", 0, playerData[0][4]);
			space.put("playerHealth", 0, playerData[0][4]);
		}
		if (playerData[1][4] != currentHP1) {
			currentHP2 = playerData[1][4];
			space.put("playerHealth", 1, playerData[1][4]);
			space.put("playerHealth", 1, playerData[1][4]);
		}

	}
}
