package THE_GAME;

import java.awt.Canvas;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Game extends Canvas implements Runnable {

	private static final long serialVersionUID = -6914405215118544814L;

	int WIDTH = 980, HEIGHT = WIDTH / 12 * 9;

	public Game() {
<<<<<<< Updated upstream
		new Window(WIDTH, HEIGHT, "Title", this);
=======
		handler = new Handler();
		this.addKeyListener(new KeyInput(handler));
		
		
		new Window(WIDTH, HEIGHT, "Title",this);
		//Den her gut tilføjer og kontrollerer alle objekter i spillet.
		//Spilleren bliver tilføjet her. Det skal selvfølgelig gøres via. serveren i fremtiden.
		handler.addObject(new Player(100, 100, ID.Player));
		//handler.addObject(new Player(200, 200, ID.Player2));
>>>>>>> Stashed changes
	}

	@Override
	public void run() {

	}

	public synchronized void gameStart() {

	}

	public static void main(String[] args) throws InterruptedException {

		new Game();
		while (true) {
			BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
			try {
				System.out.println("host or join");
				String command = input.readLine();
				if (command.equals("host")) {
					System.out.println("Your are hosting game");
					new Thread(new Server()).start();
					String playerName =input.readLine();
					Client client = new Client();
					client.joinGame();
					break;
				}else if(command.equals("join")) {
					System.out.println("Your are joining game");
					Client client = new Client();
					client.joinGame();
					break;
				}
			} catch (IOException e) {
			}
		}
	}

}
