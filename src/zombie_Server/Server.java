package zombie_Server;

import org.jspace.ActualField;
import org.jspace.FormalField;
import org.jspace.SequentialSpace;
import org.jspace.Space;
import org.jspace.SpaceRepository;
import org.jspace.StackSpace;


public class Server implements Runnable{
    private static String URI = "tcp://localhost:31146/?keep";
    private static SpaceRepository repository = new SpaceRepository();
    private static Space lobby = new SequentialSpace();
    private static int numberOfJoinPlayers = 0;
    private static int maxNumberOfJoinPlayers = 2;
    private static int nextID = 0;

    private static int pSpeed = 5;
    private static String state = "lobby";

    // [id][0 = x, 1 = y, 2 = valX. 3 = valY]
    private static int[][] playerData = new int[3][4];
    // [id][0 = up, 1 = down. 2 = left, 3 =right]
    private static boolean[][] playerDirection = new boolean[3][4];
    int WIDTH = 980, HEIGHT = WIDTH / 12 * 9;
    
    

    @Override
    public void run() {
        System.out.println("Server: Stating ");
        repository.add("lobby", lobby);
        repository.addGate(URI);
        System.out.println("Server: ready");
        switch (state) {
            case ("lobby"):

                try {
                    lobbyState();
                } catch (InterruptedException e) {
                }
            case ("initGame"):
			try {
				initGame();
			} catch (InterruptedException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
            case ("game"):
                try {
                    game();
                } catch (InterruptedException e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
        }

    }

    private static void game() throws InterruptedException {
        for (int i = 0; i < numberOfJoinPlayers; i++) {
            lobby.put("beginGame");
        }

		int i = 0;
		while (true){
		Object[] u = lobby.get(new ActualField("playerJoined"),new FormalField(Boolean.class));
		if ((boolean)u[1]){
			i++;
			if (i == numberOfJoinPlayers){
				break;
			}
		}

		}
        System.out.println("Server: Game begin");
        while (state.equals("game")) {
            Object[] player = lobby.getp(new FormalField(Integer.class), new ActualField("move"),
                    new FormalField(String.class));
            if (player != null) {
                int id = (int) player[0];
//                System.out.println("lobby test: 0:" + player[0] +", 1: " + player[1] + ", 2: "+  player[2]);
                switch (player[2] + "") {
                    case ("left"):

                        playerData[id][2] = -pSpeed;
                        playerDirection[id][2] = true;

                        break;
                    case ("right"):

                        playerData[id][2] = pSpeed;
                        playerDirection[id][3] = true;

                        break;
                    case ("up"):


                        playerData[id][3] = -pSpeed;
                        playerDirection[id][0] = true;

                        break;
                    case ("down"):
                        playerData[id][3] = pSpeed;
                        playerDirection[id][1] = true;
                        break;
                    default:

                }
            }
            player = lobby.getp(new FormalField(Integer.class), new ActualField("stop"), new FormalField(String.class));
            if (player != null) {
                int id = (int) player[0];
                switch (player[2] + "") {
                    case ("left"):

                        playerDirection[id][2] = false;
                        if (playerDirection[id][3]) {
                            playerData[id][2] = pSpeed;
                        } else {
                            playerData[id][2] = 0;
                        }

                        break;
                    case ("right"):


                        playerDirection[id][3] = false;
                        if (playerDirection[id][2]) {
                            playerData[id][2] = -pSpeed;
                        } else {
                            playerData[id][2] = 0;
                        }
                        break;
                    case ("up"):

                        playerDirection[id][0] = false;
                        if (playerDirection[id][1]) {
                            playerData[id][3] = pSpeed;
                        } else {
                            playerData[id][3] = 0;
                        }
                        break;
                    case ("down"):
                        playerDirection[id][1] = false;
                        if (playerDirection[id][0]) {
                            playerData[id][3] = -pSpeed;
                        } else {
                            playerData[id][3] = 0;
                        }
                        break;
                    default:
                }
            }
        }
    }

    private static void initGame() throws InterruptedException {
        for (int i = 0; i < numberOfJoinPlayers; i++) {
            playerData[i][0] = 200; // set x
            playerData[i][1] = 200; // set y
            playerData[i][2] = 0; // set valX
            playerData[i][3] = 0; // set valY
        }
        //Player 1
        lobby.put(0, 0, "move", playerData[0][0], playerData[0][1]);
        lobby.put(1, 0, "move", playerData[0][0], playerData[0][1]);
        //Player 2
        lobby.put(0, 1, "move", playerData[1][0], playerData[1][1]);
        lobby.put(1, 1, "move", playerData[1][0], playerData[1][1]);
        new Thread(new TickServer(lobby, playerData,playerDirection)).start();
        state = "game";

    }

    private static void lobbyState() throws InterruptedException {
    	for(int i = 0; i < maxNumberOfJoinPlayers; i++) {
    		lobby.put("ServerExists"); //Lets the menu know that players can join now.    		
    	}
        
    	lobby.put("createID", nextID);
        while (true) {
            Object[] t = lobby.get(new ActualField("gotIt"), new ActualField(nextID));
            System.out.println("Server: Player " + numberOfJoinPlayers + " has joined");

            numberOfJoinPlayers++;
            if (numberOfJoinPlayers < maxNumberOfJoinPlayers) {
                nextID = numberOfJoinPlayers;
                lobby.put("createID", numberOfJoinPlayers);
                for(int i = 0; i < numberOfJoinPlayers; i++) {
                	lobby.put("#Players", numberOfJoinPlayers);                	
                }
            } else {
            	for(int i = 0; i < numberOfJoinPlayers; i++) {
            		lobby.get(new ActualField("ReadyPressed"));
            	}
                state = "initGame";
                break;
            }
        }
    }

}
