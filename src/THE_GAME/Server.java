package THE_GAME;

import java.util.ArrayList;

import org.jspace.ActualField;
import org.jspace.FormalField;
import org.jspace.SequentialSpace;
import org.jspace.Space;
import org.jspace.SpaceRepository;

public class Server implements Runnable {
    private String URI = "tcp://localhost:31145/?keep";
    private SpaceRepository repository = new SpaceRepository();
    private Space lobby = new SequentialSpace();
    private int numberOfJoinPlayers = 0;
    private int maxNumberOfJoinPlayers = 1;
    private int nextID = 0;
    private ArrayList<Player> playerList = new ArrayList<Player>();
    private ArrayList<Player> playerTick = new ArrayList<Player>();

    public Server() {

    }

    public void run() {
        repository.add("lobby", lobby);

        repository.addGate(URI);
        try {
            lobbyState();
            gameState();
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

    }

    public void lobbyState() throws InterruptedException {
        lobby.put("createID", nextID);
        nextID++;
        while (true) {

            Object[] t = lobby.get(new ActualField("gotID"), new ActualField(nextID));
            playerList.add(new Player(200, 200, 0));
            numberOfJoinPlayers++;
            System.out.println("Server: Player" + numberOfJoinPlayers + " has join");
            if (numberOfJoinPlayers < maxNumberOfJoinPlayers) {
                nextID = numberOfJoinPlayers;
                lobby.put("createID", numberOfJoinPlayers);
            } else {
                for (int i = 0; i < numberOfJoinPlayers; i++) {
                    lobby.put(i, "go", numberOfJoinPlayers);
                }
                break;
            }

        }
    }

    public void gameState() throws InterruptedException {
        while (true) {
            int frames = 0;
            long timer = System.currentTimeMillis();
            long lastTime = System.nanoTime();
            double amountOfTicks = 60.0;
            double ns = 1000000000 / amountOfTicks;
            double delta = 0.0;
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
            Object[] player = lobby.getp(new FormalField(Integer.class), new ActualField("move"),
                    new FormalField(String.class));
            if (player != null) {
                System.out.println(player[2]);
                switch (player[2] + "") {
                    case ("left"):
                        playerList.get((int) player[0]).setVelX(-3);
                        playerTick.add(playerList.get((int) player[0]));
                        break;
                    case ("right"):
                        playerList.get((int) player[0]).setVelX(3);
                        playerTick.add(playerList.get((int) player[0]));
                        break;
                    case ("up"):
                        playerList.get((int) player[0]).setVelY(-3);
                        playerTick.add(playerList.get((int) player[0]));
                        break;
                    case ("down"):
                        playerList.get((int) player[0]).setVelY(3);
                        playerTick.add(playerList.get((int) player[0]));
                        break;
                    default:

                }
            }
            player = lobby.getp(new FormalField(String.class), new ActualField("stop"), new FormalField(String.class));
            if (player != null) {
                switch (player[2] + "") {
                    case ("left"):

                        break;
                    case ("right"):

                        break;
                    case ("up"):

                        break;
                    case ("down"):

                        break;
                    default:

                }
            }
        }
    }

    public void tick() throws InterruptedException {
        for (int i = 0; i < playerTick.size(); i++) {
            System.out.println("tick");
            playerTick.get(i).tick();
            lobby.put(0, "move", playerTick.get(i));
        }
    }

}
