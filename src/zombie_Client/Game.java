package zombie_Client;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferStrategy;
import java.io.IOException;
import java.net.UnknownHostException;

import org.jspace.ActualField;
import org.jspace.FormalField;
import org.jspace.RemoteSpace;

public class Game extends Canvas implements Runnable {
	private static final long serialVersionUID = -6914405215118544814L;
	private static Client client;

	private Thread gameThread;
	private boolean gameActive;
	private Window window;
	int WIDTH = 980, HEIGHT = WIDTH / 12 * 9;
	private String URI = "tcp://localhost:31146/lobby?keep";
	private RemoteSpace lobby;
	// [id][0 = x,1 = y]
	private static int[][] playerData = new int[2][2];
	// [id][0 = x, 1 = y, 2 = boolean]
	private static int[][] zombieData = new int[10][3];
	private static Thread[] zombieThread = new Thread[10];

	private Menu menu;
<<<<<<< Updated upstream

=======
	private ImageCanvas imgCan;
	
	
>>>>>>> Stashed changes
	public enum STATE {
		Menu, Game;
	}

	public STATE gameState = STATE.Menu;

	public Game(Client client) throws UnknownHostException, IOException, InterruptedException {
		Game.client = client;
		menu = new Menu(this, client);
		this.addMouseListener(menu);
<<<<<<< Updated upstream
		window = new Window(WIDTH, HEIGHT, "Zombie Menu", this);

=======
		window = new Window(WIDTH, HEIGHT, "Zombie Menu",this);
		imgCan = new ImageCanvas();
		
>>>>>>> Stashed changes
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
				if (gameState == STATE.Game) {
					zombieAddRemove();
				}
			} catch (InterruptedException e) {
				e.printStackTrace();
			} catch (UnknownHostException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (IOException e) {
				// TODO Auto-generated catch block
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

	@SuppressWarnings("deprecation")
	private void render() throws InterruptedException, UnknownHostException, IOException {
		BufferStrategy bs = this.getBufferStrategy();
		if (bs == null) {
			this.createBufferStrategy(3);
			return;
		}

		Graphics g = bs.getDrawGraphics();

		if (gameState == STATE.Menu) {
			g.setColor(Color.black);
			g.fillRect(0, 0, WIDTH, HEIGHT);
			menu.render(g);
		} else {

<<<<<<< Updated upstream
			g.setColor(Color.GRAY);
			g.fillRect(0, 0, WIDTH, HEIGHT);
=======
			Graphics g = bs.getDrawGraphics();
			
			if(gameState == STATE.Menu) {
				
				imgCan.paint(g);
				g.setColor(Color.black);
				g.fillRect(0, 0, WIDTH, HEIGHT);
				menu.render(g);
				
				
			} else {
				

				g.setColor(Color.GRAY);
				g.fillRect(0, 0, WIDTH, HEIGHT);
			
>>>>>>> Stashed changes
			for (int i = 0; i < playerData.length; i++) {
				if (i == 0) {
					g.setColor(Color.BLUE);
				} else if (i == 1) {
					g.setColor(Color.RED);
				} else if (i == 2) {
					g.setColor(Color.GREEN);
				}
				g.fillRect(playerData[i][0], playerData[i][1], 24, 24);
			}

			for (int i = 0; i < zombieData.length; i++) {
				if (zombieData[i][2] > 0) {
					g.setColor(Color.GREEN);
					g.fillRect(zombieData[i][0], zombieData[i][1], 20, 20);
				}
			}
		}
//			handlerPlayer.render(g);
//		handlerPlayer.render2(g);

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

	public void setServer() throws UnknownHostException, IOException {
		System.out.println("We set the game server");
		lobby = new RemoteSpace(URI);
		new Thread(new PlayerData(client.getID(), playerData)).start();
		this.addKeyListener(new Keys(lobby, client));
		window.setTitle("Zombie game player: " + client.getID());
		gameState = STATE.Game;
	}

	public void zombieAddRemove() throws InterruptedException, UnknownHostException, IOException {
		Object[] t = lobby.getp(new ActualField(client.getID()), new ActualField("addZombie"),
				new FormalField(Integer.class), new FormalField(Integer.class), new FormalField(Integer.class));
		if (t != null) {
			int zombieID = (int) t[2];
			int x = (int) t[3];
			int y = (int) t[4];
			zombieThread[zombieID] = new Thread(new ZombieData(client.getID(), zombieID, zombieData));
			zombieThread[zombieID].start();
			zombieData[zombieID][0] = x;
			zombieData[zombieID][1] = y;
			zombieData[zombieID][2] = 1;
		}
		t = lobby.getp(new ActualField(client.getID()), new ActualField("remove"), new FormalField(Integer.class));
		if (t != null) {
			int zombieID = (int) t[2];
			zombieThread[zombieID].stop();
			zombieData[zombieID][2] = 0;
		}
	}
}