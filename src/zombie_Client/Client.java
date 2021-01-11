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

public class Client extends Canvas implements Runnable {
//	private String URI = "tcp://localhost:31146/lobby?keep";
	private String URI = "tcp://localhost:80/lobby?keep";
//	private String URI = "tcp://2.tcp.ngrok.io:12224/lobby?keep"; 
	private RemoteSpace lobby;
	private int id;
	
	Thread menuThread;
	boolean menuActive;
	int WIDTH = 980, HEIGHT = WIDTH / 12 * 9;

	
	public void createMenu() throws UnknownHostException, IOException, InterruptedException {
		new Game(this);
	}
public class Client {
    	private String URI = "tcp://localhost:31146/lobby?keep";
//    private String URI = "tcp://localhost:80/lobby?keep";
//    	private String URI = "tcp://2.tcp.ngrok.io:12224/lobby?keep";
    private RemoteSpace lobby;
    private int id;

	public void joinGame() throws UnknownHostException, IOException, InterruptedException {

		System.out.println("Client: joinGame");
		lobby = new RemoteSpace(URI);

		Object[] t = lobby.get(new ActualField("createID"), new FormalField(Integer.class));
		id = (int) t[1];
		System.out.println("Client: " + id);
		lobby.put("gotIt", id);
		System.out.println("Client: getID");

		lobby.get(new ActualField("beginGame"));
		System.out.println("Client: beginGame");
		new Game(this);

	}

	public int getID() {
		return id;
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
		while (menuActive) {
			tick();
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
		menuStop();

	}
	
	private void tick() {

	}

	private void render() throws InterruptedException {
		BufferStrategy bs = this.getBufferStrategy();
		if (bs == null) {
			this.createBufferStrategy(3);
			return;
		}

		Graphics g = bs.getDrawGraphics();

		g.setColor(Color.BLACK);

		g.fillRect(0, 0, WIDTH, HEIGHT);

		g.dispose();
		bs.show();
	}
	
	public synchronized void menuStart() {
		menuThread = new Thread(this);
		menuActive = true;
		menuThread.start();
	}

	public synchronized void menuStop() {
		try {
			menuThread.join();
			menuActive = false;
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
