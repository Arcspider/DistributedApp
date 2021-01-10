package zombie_Client;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferStrategy;
import java.io.IOException;
import java.net.UnknownHostException;
import java.util.ArrayList;

import org.jspace.RemoteSpace;

public class Game extends Canvas implements Runnable {
	private static final long serialVersionUID = -6914405215118544814L;
	private static Client client;

	Thread gameThread;
	boolean gameActive;
	int WIDTH = 980, HEIGHT = WIDTH / 12 * 9;
	private HandlerPlayer handlerPlayer;
//	private String URI = "tcp://localhost:31146/lobby?keep";
	private String URI = "tcp://localhost:80/lobby?keep";
//	private String URI =  "tcp://4.tcp.ngrok.io:15984/lobby?keep";
	private RemoteSpace lobby;
	private ArrayList<Player> player = new ArrayList<Player>();

	public Game(Client client) throws UnknownHostException, IOException, InterruptedException {
		this.client = client;
		new Thread(new GameData(client.getID(), player)).start();
		new Window(WIDTH, HEIGHT, "Title" + client.getID(), this);
		lobby = new RemoteSpace(URI);

		handlerPlayer = new HandlerPlayer(player, client);
		this.addKeyListener(new Keys(lobby, client));
	}

	@Override
	public void run() {
		int frames = 0;
		long timer = System.currentTimeMillis();
		long lastTime = System.nanoTime();
		double amountOfTicks = 30.0;
		double ns = 1000000000 / amountOfTicks;
		double delta = 0.0;
		long now = System.nanoTime();
		while (gameActive) {

			try {
				render();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			frames++;

			if (System.currentTimeMillis() - timer > 1000) {
				timer += 1000;
//				System.out.println("FPS: " + frames);
				frames = 0;
			}
		}
		gameStop();

	}

	private void render() throws InterruptedException {
		if (!player.isEmpty()) {
			BufferStrategy bs = this.getBufferStrategy();
			if (bs == null) {
				this.createBufferStrategy(3);
				return;
			}

			Graphics g = bs.getDrawGraphics();

			g.setColor(Color.GRAY);
//		System.out.println("rendered");
			g.fillRect(0, 0, WIDTH, HEIGHT);

			handlerPlayer.render(g);
//		handlerPlayer.render2(g);

			g.dispose();
			bs.show();
		}
	}

	public synchronized void gameStart() {
		gameThread = new Thread(this);
		gameActive = true;
		gameThread.start();
	}

	public synchronized void gameStop() {
		try {
			gameThread.join();
			gameActive = false;
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}