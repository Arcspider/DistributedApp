package THE_GAME;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferStrategy;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.UnknownHostException;

import org.jspace.ActualField;
import org.jspace.FormalField;
import org.jspace.RemoteSpace;

public class Game extends Canvas implements Runnable {
	private static final long serialVersionUID = -6914405215118544814L;
	private static Client client;

	Thread gameThread;
	boolean gameActive;
	int WIDTH = 980, HEIGHT = WIDTH / 12 * 9;

	private HandlerPlayer handlerPlayer;
	private String URI = "tcp://localhost:31145/lobby?keep";
	private RemoteSpace lobby;

	public Game() throws UnknownHostException, IOException, InterruptedException {
		handlerPlayer = new HandlerPlayer();
		lobby = new RemoteSpace(URI);
		this.addKeyListener(new KeyInput(handlerPlayer, client));
		Object[] p = lobby.get(new ActualField(client.getID()), new ActualField("go"), new FormalField(Integer.class));
		new Window(WIDTH, HEIGHT, "Title", this);

		int number = (int) p[2];
		// Den her gut tilføjer og kontrollerer alle objekter i spillet.
		// Spilleren bliver tilføjet her. Det skal selvfølgelig gøres via. serveren i
		// fremtiden.

		for (int i = 0; i < number; i++) {
			//handlerPlayer.addObject(new Player(200, 200, "p" + i));
			handlerPlayer.objects.put(new Player(100, 100, "p" + i));
		}
		System.out.println("test");
		// handler.addObject(new Player(200, 200, ID.Player2));
	}

	@Override
	public void run() {
		int frames = 0;
		long timer = System.currentTimeMillis();
		long lastTime = System.nanoTime();
		double amountOfTicks = 60.0;
		double ns = 1000000000 / amountOfTicks;
		double delta = 0.0;
		while (gameActive) {
			long now = System.nanoTime();
			delta += (now - lastTime) / ns;
			lastTime = now;
			while (delta >= 1) {
				try {
					tick();
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				delta--;
			}
			if (gameActive) {
				try {
					render();
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			frames++;

			if (System.currentTimeMillis() - timer > 1000) {
				timer += 1000;
				//System.out.println("FPS: " + frames);
				frames = 0;
			}
		}
		gameStop();
	}

	private void tick() throws InterruptedException {
		handlerPlayer.tick2();
	}

	private void render() throws InterruptedException {
		BufferStrategy bs = this.getBufferStrategy();
		if (bs == null) {
			this.createBufferStrategy(3);
			return;
		}

		Graphics g = bs.getDrawGraphics();

		g.setColor(Color.gray);
		g.fillRect(0, 0, WIDTH, HEIGHT);

		handlerPlayer.render2(g);

		g.dispose();
		bs.show();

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

	public static void main(String[] args) throws IOException, InterruptedException {
		BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
		while (true) {
			System.out.println("host or join: ");
			String s = input.readLine();
			if (s.equals("host")) {
				new Thread(new Server()).start();
				System.out.println("Join game yes or no: ");
				s = input.readLine();
				if (s.equals("yes")) {
					client = new Client();
					client.joinGame();
				}
			} else if (s.equals("join")) {
				client = new Client();
				client.joinGame();
			} else if (s.equals("ready")) {
				
				new Game();
			}
		}
	}
}
