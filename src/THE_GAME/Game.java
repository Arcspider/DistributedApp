package THE_GAME;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferStrategy;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.UnknownHostException;
import java.util.ArrayList;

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
    private ArrayList<Player> player = new ArrayList<Player>();

    public Game() throws UnknownHostException, IOException, InterruptedException {
        new Window(WIDTH, HEIGHT, "Title", this);
        lobby = new RemoteSpace(URI);
        new Thread(new GameData(player)).start();
        handlerPlayer = new HandlerPlayer(player, client);
        this.addKeyListener(new KeyInput(lobby, client));
        //Object[] p = lobby.get(new ActualField(client.getID()), new ActualField("go"), new FormalField(Integer.class));

//        handlerPlayer.fromServer.put(new Player(200, 200, 0), client.getID());
//		handlerPlayer.fromServer.put(new Player(300,300,1),client.getID());


    }

    @Override
    public void run() {
        int frames = 0;
        long timer = System.currentTimeMillis();
        long lastTime = System.nanoTime();
        double amountOfTicks = 60.0;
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
        System.out.println("host or join: ");
        while (true) {
            String s = input.readLine();
            switch (s) {
                case "host":
                    new Thread(new Server()).start();
                    System.out.println("Join game yes or no: ");
                    s = input.readLine();
                    if (s.equals("yes")) {
                        System.out.println("Enter game with: ready ");
                        client = new Client();
                        client.joinGame();
                    }
                    break;
                case "join":
                    System.out.println("Enter game with: ready ");
                    client = new Client();
                    client.joinGame();
                    break;
                case "ready":
                    new Game();
                    break;
            }
        }
    }
}
