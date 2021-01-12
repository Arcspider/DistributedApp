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
import zombie_Server.Zombie;

public class Game extends Canvas implements Runnable {
    private static final long serialVersionUID = -6914405215118544814L;
    private static Client client;

    Thread gameThread;
    boolean gameActive;
    int WIDTH = 980, HEIGHT = WIDTH / 12 * 9;
    private HandlerPlayer handlerPlayer;
    private String URI = "tcp://localhost:31146/lobby?keep";
    //	private String URI = "tcp://localhost:80/lobby?keep";
//	private String URI =  "tcp://2.tcp.ngrok.io:12224/lobby?keep";
    private RemoteSpace lobby;
    // [id][0 = x,1 = y]
    private static int[][] playerData = new int[2][2];
    private static Zombie[] zombieData = new Zombie[2];

    public Game(Client client) throws UnknownHostException, IOException, InterruptedException {
        Game.client = client;
        new Thread(new GameData(client.getID(), playerData)).start();
        new Window(WIDTH, HEIGHT, "Title" + client.getID(), this);
        lobby = new RemoteSpace(URI);

        //handlerPlayer = new HandlerPlayer(playerData, client);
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
        BufferStrategy bs = this.getBufferStrategy();
        if (bs == null) {
            this.createBufferStrategy(3);
            return;
        }

        Graphics g = bs.getDrawGraphics();

        g.setColor(Color.GRAY);

        g.fillRect(0, 0, WIDTH, HEIGHT);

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
			Object[] t = lobby.get(new FormalField(Integer.class),new FormalField(Integer.class), new ActualField("Zombie"), new FormalField(Integer.class));
				g.setColor(Color.GREEN);
				g.fillRect((int) t[0], (int) t[1], (int) t[3], (int) t[3]);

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
}