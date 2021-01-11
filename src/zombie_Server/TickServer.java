package zombie_Server;

import java.util.ArrayList;

import org.jspace.Space;

public class TickServer implements Runnable {

	private Space space;

	private final int MAX_FRAMESKIP = 5;
	private final int TICKS_PER_SECOND = 25;
	private final int SKIP_TICKS = 1000 / TICKS_PER_SECOND;
	private int[][] playerData;
	private boolean[][] playerD;

	public TickServer(Space space, int[][] playerData, boolean[][] playerD) {
		this.space = space;
		this.playerData = playerData;
		this.playerD = playerD;
	}

	@Override
	public void run() {
		double next_game_tick = System.currentTimeMillis();
		int loops;
		while (true) {
			int frames = 0;
			long timer = System.currentTimeMillis();
			long lastTime = System.nanoTime();
			double amountOfTicks = 10.0;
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
		// Tick Player 1
		playerData[0][0] = playerData[0][0] + playerData[0][2];
		playerData[0][1] = playerData[0][1] + playerData[0][3];
		// Tick Player 2
		playerData[1][0] = playerData[1][0] + playerData[1][2];
		playerData[1][1] = playerData[1][1] + playerData[1][3];
		// Tick Player 1
		playerData[2][0] = playerData[2][0] + playerData[2][2];
		playerData[2][1] = playerData[2][1] + playerData[2][3];
		broadcast();
	}

	private void broadcast() throws InterruptedException {
		if (playerD[0][0] || playerD[0][1] || playerD[0][2] || playerD[0][3]) {
			space.put(0, 0, "move", playerData[0][0], playerData[0][1]);
			space.put(1, 0, "move", playerData[0][0], playerData[0][1]);
			space.put(2, 0, "move", playerData[0][0], playerData[0][1]);
		}
		if (playerD[1][0] || playerD[1][1] || playerD[1][2] || playerD[1][3]) {
			space.put(0, 1, "move", playerData[1][0], playerData[1][1]);
			space.put(1, 1, "move", playerData[1][0], playerData[1][1]);
			space.put(2, 1, "move", playerData[1][0], playerData[1][1]);
		}
		if (playerD[2][0] || playerD[2][1] || playerD[2][2] || playerD[2][3]) {
			space.put(0, 2, "move", playerData[2][0], playerData[2][1]);
			space.put(1, 2, "move", playerData[2][0], playerData[2][1]);
			space.put(2, 2, "move", playerData[2][0], playerData[2][1]);
		}
	}
}
