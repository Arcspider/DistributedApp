package zombie_Client;

import java.awt.*;
import java.awt.image.BufferStrategy;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.UnknownHostException;

import javax.imageio.ImageIO;

import org.jspace.ActualField;
import org.jspace.FormalField;
import org.jspace.RemoteSpace;

public class Game extends Canvas implements Runnable {
    private static final long serialVersionUID = -6914405215118544814L;
    private static Client client;

    private Thread gameThread;
    private boolean gameActive;

    private boolean p0Alive = true;
    private boolean p1Alive = true;

    private Window window;
    int WIDTH = 980, HEIGHT = WIDTH / 12 * 9;
    private String URI = "tcp://localhost:31146/lobby?keep";
    private RemoteSpace lobby;
    // [id][0 = x,1 = y]
    private static int[][] playerData = new int[2][2];
    // [id][0 = x, 1 = y, 2 = boolean]
    private static int maxZombies = 10;
    private static int[][] zombieData = new int[maxZombies][3];
    private static int[][][] bulletData = new int[2][5][3];
    private int hp1 = 5, hp2 = hp1;
    private int score = 0;

    private Menu menu;

    public enum STATE {
        Menu, Game, GameOver;
    }

    public STATE gameState = STATE.Menu;

    public Game(Client client) throws UnknownHostException, IOException, InterruptedException {
        Game.client = client;
        menu = new Menu(this, client);
        this.addMouseListener(menu);
        window = new Window(WIDTH, HEIGHT, "Zombie Game", this);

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

        } else if (gameState == STATE.GameOver) {

            BufferedImage image = ImageIO.read(new File("gameOver.png"));
            g.drawImage(image, 0, 0, this);

            image = ImageIO.read(new File("highscore.png"));
            g.drawImage(image, 270, 520, this);

            Font fnt = new Font("arial", 1, 40);
            g.setFont(fnt);
            g.setColor(Color.RED);
            g.drawString("Your score: " + score, 370, 575);

        } else {


            BufferedImage image = ImageIO.read(new File("zombieBackground.jpg"));
            g.drawImage(image, 0, 0, this);
            for (int[][] bulletDatum : bulletData) {
                for (int[] ints : bulletDatum) {
                    if (ints[2] == 1) {
                        BufferedImage image2 = ImageIO.read(new File("bullet.png"));
                        g.drawImage(image2, ints[0], ints[1], this);
                    }
                }
            }

            if (p0Alive) {
                Object[] getP0LifeStatus = lobby.getp(new ActualField("playerDied"), new ActualField(0));
                if (getP0LifeStatus != null) {
                    p0Alive = false;
                }
            }
            if (p1Alive) {
                Object[] getP1LifeStatus = lobby.getp(new ActualField("playerDied"), new ActualField(1));
                if (getP1LifeStatus != null) {
                    p1Alive = false;
                }
            }

            if (p0Alive) {
                BufferedImage image2 = ImageIO.read(new File("24x24steve.png"));
                g.drawImage(image2, playerData[0][0], playerData[0][1], this);
            } else {
                BufferedImage image2 = ImageIO.read(new File("24x24skeleton.png"));
                g.drawImage(image2, playerData[0][0], playerData[0][1], this);
            }
            if (p1Alive) {
                BufferedImage image2 = ImageIO.read(new File("24x24alex.png"));
                g.drawImage(image2, playerData[1][0], playerData[1][1], this);
            } else {
                BufferedImage image2 = ImageIO.read(new File("24x24skeleton.png"));
                g.drawImage(image2, playerData[1][0], playerData[1][1], this);
            }

            if (!p0Alive && !p1Alive) {
                gameState = STATE.GameOver;
            }

            for (int[] zombies : zombieData) {
                if (zombies != null) {
                        BufferedImage image2 = ImageIO.read(new File("20x20zombie.png"));
                        g.drawImage(image2, zombies[0], zombies[1], this);
                }
            }
            playerHealthDraw(g);
        }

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
        lobby = new RemoteSpace(URI);
        new Thread(new PlayerData(client.getID(), playerData)).start();
        new Thread(new BulletData(client.getID(), bulletData)).start();
        for (int i = 0; i < maxZombies; i = i + 5) {
            new Thread(new ZombieData(client.getID(), i, 5, zombieData)).start();
        }
        this.addKeyListener(new Keys(client));
        window.setTitle("Zombie game player: " + (client.getID()+1));
        gameState = STATE.Game;
    }

    public void zombieAddRemove() throws InterruptedException, UnknownHostException, IOException {
        Object[] t = lobby.getp(new ActualField(client.getID()), new ActualField("addZombie"),
                new FormalField(Integer.class), new FormalField(Integer.class), new FormalField(Integer.class));
        if (t != null) {
            int zombieID = (int) t[2];
            int x = (int) t[3];
            int y = (int) t[4];
            zombieData[zombieID][0] = x;
            zombieData[zombieID][1] = y;
            zombieData[zombieID][2] = 1;
        }

        t = lobby.getp(new ActualField(client.getID()), new ActualField("remove"), new FormalField(Integer.class));
        if (t != null) {
            int zombieID = (int) t[2];
            // zombieThread[zombieID].stop(); //Not stopping the thread kills everything.
            zombieData[zombieID][2] = 0;
            score++;
        }
    }

    private void playerHealthDraw(Graphics g) throws InterruptedException, IOException {
        for (int i = 0; i < hp1; i++) {
            BufferedImage hpImg = ImageIO.read(new File("heart.png"));
            g.drawImage(hpImg, 5 + 25 * i, 5, this);
        }
        for (int i = 0; i < hp2; i++) {
            BufferedImage hpImg2 = ImageIO.read(new File("heart.png"));
            g.drawImage(hpImg2, 940 - 25 * i, 5, this);
        }
        Object[] hp = lobby.getp(new ActualField("playerHealth"), new FormalField(Integer.class), new FormalField(Integer.class));
        if (hp != null) {
            if ((int) hp[1] == 0) {
                hp1 = (int) hp[2];
            }
            if ((int) hp[1] == 1) {
                hp2 = (int) hp[2];
            }

        }
    }
}
