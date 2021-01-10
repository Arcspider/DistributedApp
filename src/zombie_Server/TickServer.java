package zombie_Server;

import java.util.ArrayList;

import org.jspace.Space;

import zombie_Client.Player;

public class TickServer implements Runnable {

	private Space space;
	private ArrayList<Player> playerTick;

	private final int MAX_FRAMESKIP = 5;
	private final int TICKS_PER_SECOND = 25;
	private final int SKIP_TICKS = 1000 / TICKS_PER_SECOND;

	public TickServer(Space space, ArrayList<Player> playerTick) {
		this.space = space;
		this.playerTick = playerTick;
	}

	@Override
	public void run() {
		double next_game_tick = System.currentTimeMillis();
		int loops;
		while (true) {
			int frames = 0;
			long timer = System.currentTimeMillis();
			long lastTime = System.nanoTime();
			double amountOfTicks = 60.0;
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
		for (int i = 0; i < playerTick.size(); i++) {

//            System.out.println("tick");
			if (playerTick.get(i).getId() == i) {
				playerTick.get(i).tick();
//            System.out.println(playerTick.get(i).getX() + "");
//            System.out.println("Server: tick");
//            System.out.println(""+playerTick.get(i).getY());
				broadcast(playerTick.get(i));
				
			}

		}
	}

	private void broadcast(Player player) throws InterruptedException {
		space.put(0,player.getId(), "move", player);
		space.put(1,player.getId(), "move", player);
		
	}
}
