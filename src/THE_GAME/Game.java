package THE_GAME;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferStrategy;

public class Game extends Canvas implements Runnable {

	private static final long serialVersionUID = -6914405215118544814L;
	
	Thread gameThread;
	boolean gameActive;
	int WIDTH = 980, HEIGHT = WIDTH / 12*9;
	
	private Handler handler;
	
	public Game() {
		handler = new Handler();
		this.addKeyListener(new KeyInput(handler));

		new Window(WIDTH, HEIGHT, "Title",this);

		//Den her gut tilføjer og kontrollerer alle objekter i spillet.
		//Spilleren bliver tilføjet her. Det skal selvfølgelig gøres via. serveren i fremtiden.
		Player player1 = new Player(100, 100, ID.Player);
		handler.addObject(player1);
		handler.addObject(new Player(200, 200, ID.Player2));
		handler.addObject(new Zombie((int)(Math.random()*WIDTH), (int)(Math.random()*HEIGHT),ID.Enemy, player1));
	}

	@Override
	public void run() {
		int frames = 0;
		long timer = System.currentTimeMillis();
		long lastTime = System.nanoTime();
		double amountOfTicks = 60.0;
		double ns = 1000000000/amountOfTicks;
		double delta = 0.0;
		while(gameActive) {
			long now = System.nanoTime();
			delta += (now - lastTime) / ns;
			lastTime = now;
			while(delta >= 1) {
				tick();
				delta--;
			}
			if(gameActive) {
				render();
			}
			frames++;
			
			if(System.currentTimeMillis() - timer > 1000) {
				timer += 1000;
				System.out.println("FPS: " + frames);
				frames = 0;
			}
		}
		gameStop();
	}
	
	private void tick() {
		handler.tick();
	}
	
	private void render() {
		BufferStrategy bs = this.getBufferStrategy();
		if(bs == null) {
			this.createBufferStrategy(3);
			return;
		}
		
		Graphics g = bs.getDrawGraphics();
		
		g.setColor(Color.gray);
		g.fillRect(0, 0, WIDTH, HEIGHT);
		
		handler.render(g);
		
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

	public static void main(String[] args) {
		
		new Game();
		
	}


}
