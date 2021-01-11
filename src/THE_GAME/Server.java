package THE_GAME;

import java.util.ArrayList;
import java.util.Arrays;

import org.jspace.ActualField;
import org.jspace.FormalField;
import org.jspace.SequentialSpace;
import org.jspace.Space;
import org.jspace.SpaceRepository;
import org.jspace.StackSpace;

public class Server implements Runnable {
	
    private String URI = "tcp://localhost:31145/?keep";
    private SpaceRepository repository = new SpaceRepository();
    private Space lobby = new StackSpace();
    private int numberOfJoinPlayers = 0;
    private int maxNumberOfJoinPlayers = 1;
    private int nextID = 0;
    private ArrayList<Player> playerList = new ArrayList<Player>();
    private ArrayList<Player> playerTick = new ArrayList<Player>();
    private int pSpeed=5;
    
    int WIDTH = 980, HEIGHT = WIDTH / 12 * 9;

    final int MAX_FRAMESKIP = 5;
    final int TICKS_PER_SECOND = 25;
    final int SKIP_TICKS = 1000 / TICKS_PER_SECOND;

    public Server() {

    }

    public void run() {
        repository.add("lobby", lobby);
        repository.addGate(URI);

        try {
            lobbyState();
            gameState();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

    }

    public void lobbyState() throws InterruptedException {
        lobby.put("createID", nextID);
        while (true) {
            Object[] t = lobby.get(new ActualField("gotID"), new ActualField(nextID));
            System.out.println("Server: Player " + numberOfJoinPlayers + " has joined");
            playerList.add(new Player(200, 200, 0));
            numberOfJoinPlayers++;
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
        double next_game_tick = System.currentTimeMillis();
        int loops;
        while (true) {
            int frames = 0;
            long timer = System.currentTimeMillis();
            long lastTime = System.nanoTime();
            double amountOfTicks = 60.0;
            double ns = 1000000000 / amountOfTicks;
            double delta = 0.0;
            long now = System.nanoTime();
            loops = 0;


            delta += (now - lastTime) / ns;
//            System.out.println((double)delta+"");
//            while (delta >= 1.0) {
            while (System.currentTimeMillis() > next_game_tick
                    && loops < MAX_FRAMESKIP) {
                try {
//                    System.out.println("tick tock");
                    tick();
                    next_game_tick += SKIP_TICKS;
                    loops++;
                } catch (InterruptedException e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
                delta--;
            }
            Object[] player = lobby.getp(new FormalField(Integer.class), new ActualField("move"),
                    new FormalField(String.class));
            if (player != null) {
//                System.out.println("lobby test: 0:" + player[0] +", 1: " + player[1] + ", 2: "+  player[2]);
                switch (player[2] + "") {
                    case ("left"):
                    	playerList.get((int) player[0]).setVelX(-pSpeed);
                    	playerTick.add(playerList.get((int) player[0]));
                    	playerList.get((int) player[0]).setDirection("left",true);
                        break;
                    case ("right"):
                        playerList.get((int) player[0]).setVelX(pSpeed);
                        playerTick.add(playerList.get((int) player[0]));
                        playerList.get((int) player[0]).setDirection("right",true);
                        break;
                    case ("up"):
                        playerList.get((int) player[0]).setVelY(-pSpeed);
                        playerTick.add(playerList.get((int) player[0]));
                        playerList.get((int) player[0]).setDirection("up",true);
                        break;
                    case ("down"):
                        playerList.get((int) player[0]).setVelY(pSpeed);
                        playerTick.add(playerList.get((int) player[0]));
                        playerList.get((int) player[0]).setDirection("down",true);
                        break;
                    default:

                }
            }
            player = lobby.getp(new FormalField(Integer.class), new ActualField("stop"), new FormalField(String.class));
            if (player != null) {
                switch (player[2] + "") {
                    case ("left"):
                    	playerList.get((int) player[0]).setDirection("left",false);
                    	if(playerList.get((int) player[0]).getDirection("right") == true) {
                    		playerList.get((int) player[0]).setVelX(pSpeed);
                    	} else {
                    		playerList.get((int) player[0]).setVelX(0);                    		
                    	}
                        playerTick.remove(playerList.get((int) player[0]));
                        break;
                    case ("right"):
                    	playerList.get((int) player[0]).setDirection("right",false);
                    	if(playerList.get((int) player[0]).getDirection("left") == true) {
                    		playerList.get((int) player[0]).setVelX(-pSpeed);
                    	} else {
                    		playerList.get((int) player[0]).setVelX(0);                    		
                    	}
                        playerTick.remove(playerList.get((int) player[0]));
                        break;
                    case ("up"):
                    	playerList.get((int) player[0]).setDirection("up",false);
                    	if(playerList.get((int) player[0]).getDirection("down") == true) {
                    		playerList.get((int) player[0]).setVelY(pSpeed);
                    	} else {
                    		playerList.get((int) player[0]).setVelY(0);                    		
                    	}
                        playerTick.remove(playerList.get((int) player[0]));
                        break;
                    case ("down"):
                    	playerList.get((int) player[0]).setDirection("down",false);
                    	if(playerList.get((int) player[0]).getDirection("up") == true) {
                    		playerList.get((int) player[0]).setVelY(-pSpeed);
                    	} else {
                    		playerList.get((int) player[0]).setVelY(0);                    		
                    	}
                        playerTick.remove(playerList.get((int) player[0]));
                        break;
                    default:

                }
            }
        }
    }

    public void tick() throws InterruptedException {
        for (int i = 0; i < playerTick.size(); i++) {

//            System.out.println("tick");
            if(playerTick.get(i).getId() == i){
                playerTick.get(i).tick();
//            System.out.println(playerTick.get(i).getX() + "");
//            System.out.println("Server: tick");
//            System.out.println(""+playerTick.get(i).getY());
                lobby.put(playerTick.get(i).getId(), "move", playerTick.get(i));
            }


        }
    }

}
