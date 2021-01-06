package THE_GAME;

import java.awt.Canvas;

public class Game extends Canvas implements Runnable {

	private static final long serialVersionUID = -6914405215118544814L;
	
	int WIDTH = 980, HEIGHT = WIDTH / 12*9;
	
	public Game() {
		new Window(WIDTH, HEIGHT, "Title",this);
	}

	@Override
	public void run() {
		
		
		
	}
	
	public synchronized void gameStart() {
		
	}

	public static void main(String[] args) {
		
		new Game();
		
	}


}
