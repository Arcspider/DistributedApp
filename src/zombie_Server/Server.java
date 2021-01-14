package zombie_Server;

import org.jspace.ActualField;
import org.jspace.FormalField;
import org.jspace.SequentialSpace;
import org.jspace.Space;
import org.jspace.SpaceRepository;
import org.jspace.StackSpace;

public class Server implements Runnable {
    private static int numberOfJoinPlayers = 0;
    private static int maxNumberOfJoinPlayers = 2;
    private static int maxZombiesTotal = 20, maxZombiesInitial = 5, zomTimer = 0, zombCurrent = maxZombiesInitial;

    // [id][0 = x, 1 = y, 2 = valX. 3 = valY]
    private static int[][] playerData = new int[maxNumberOfJoinPlayers][7];
    private static Zombie[] zombieData = new Zombie[maxZombiesTotal];
    // [id][0 = up, 1 = down. 2 = left, 3 =right]
    private static boolean[][] playerDirection = new boolean[maxNumberOfJoinPlayers][4];
    //	[PlayerID][bulletID][0 = x, 1 = y, 2= valX, 3= valY, 4=boolean]
    private static int[][][] bulletData = new int[2][5][5];

    int WIDTH = 980, HEIGHT = WIDTH / 12 * 9;

    final int MAX_FRAMESKIP = 5;
    final int TICKS_PER_SECOND = 25;
    final int SKIP_TICKS = 1000 / TICKS_PER_SECOND;
    private static String URI = "tcp://localhost:31146/?keep";
    private static SpaceRepository repository = new SpaceRepository();
    private static Space lobby = new SequentialSpace();

    private static int nextID = 0;

    private static int pSpeed = 5;
    private static String state = "lobby";
    private static int bSpeed = 7;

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
        while (true) {
            Object[] u = lobby.get(new ActualField("playerJoined"), new FormalField(Boolean.class));
            if ((boolean) u[1]) {
                i++;
                if (i == numberOfJoinPlayers) {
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
                if (playerData[id][6] == 1) {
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
            player = lobby.getp(new FormalField(Integer.class), new ActualField("bullet"),
                    new FormalField(String.class));
            if (player != null) {
                int id = (int) player[0];
                if (playerData[id][6] == 1) {
//                System.out.println("lobby test: 0:" + player[0] +", 1: " + player[1] + ", 2: "+  player[2]);
                    switch (player[2] + "") {
                        case ("left"):
                            for (int j = 0; j < bulletData[id].length; j++) {
                                if (bulletData[id][j][4] == 0) {
                                    bulletData[id][j][4] = 1;
                                    bulletData[id][j][0] = playerData[id][0] + 10;
                                    bulletData[id][j][1] = playerData[id][1] + 10;
                                    bulletData[id][j][2] = -bSpeed;
                                    bulletData[id][j][3] = 0;
                                    break;
                                }
                            }

                            break;
                        case ("right"):
                            for (int j = 0; j < bulletData[id].length; j++) {
                                if (bulletData[id][j][4] == 0) {
                                    bulletData[id][j][4] = 1;
                                    bulletData[id][j][0] = playerData[id][0] + 10;
                                    bulletData[id][j][1] = playerData[id][1] + 10;
                                    bulletData[id][j][2] = bSpeed;
                                    bulletData[id][j][3] = 0;
                                    break;
                                }
                            }

                            break;
                        case ("up"):

                            for (int j = 0; j < bulletData[id].length; j++) {
                                if (bulletData[id][j][4] == 0) {
                                    bulletData[id][j][4] = 1;
                                    bulletData[id][j][0] = playerData[id][0] + 10;
                                    bulletData[id][j][1] = playerData[id][1] + 10;
                                    bulletData[id][j][2] = 0;
                                    bulletData[id][j][3] = -bSpeed;
                                    break;
                                }
                            }
                            break;
                        case ("down"):
                            for (int j = 0; j < bulletData[id].length; j++) {
                                if (bulletData[id][j][4] == 0) {
                                    bulletData[id][j][4] = 1;
                                    bulletData[id][j][0] = playerData[id][0] + 10;
                                    bulletData[id][j][1] = playerData[id][1] + 10;
                                    bulletData[id][j][2] = 0;
                                    bulletData[id][j][3] = bSpeed;
                                    break;
                                }
                            }
                            break;
                        default:
                    }
                }
            }
        }
    }

    private static void initGame() throws InterruptedException {
        int maxHP = 5;
        for (int i = 0; i < numberOfJoinPlayers; i++) {
            playerData[i][0] = 200; // set x
            playerData[i][1] = 200; // set y
            playerData[i][2] = 0; // set valX
            playerData[i][3] = 0; // set valY
            playerData[i][4] = maxHP; // HP
            playerData[i][5] = 60; // Invul
            playerData[i][6] = 1; // Alive
        }

        createZombies(maxZombiesInitial, 20, 3, 0, playerData, bulletData);
        for (int i = 0; i < maxZombiesInitial; i++) {
            int spawnLoc = (int) (Math.random() * 4) + 1;
            if (spawnLoc == 1) {
                zombieData[i].setX((int) (Math.random() * 980));
                zombieData[i].setY(0);
            } else if (spawnLoc == 2) {
                zombieData[i].setX((int) (Math.random() * 980));
                zombieData[i].setY(980 / 12 * 9);
            } else if (spawnLoc == 3) {
                zombieData[i].setX(0);
                zombieData[i].setY((int) (Math.random() * (980 / 12 * 9)));
            } else if (spawnLoc == 4) {
                zombieData[i].setX(980);
                zombieData[i].setY((int) (Math.random() * (980 / 12 * 9)));
            }

        }
        for (int i = 0; i < maxZombiesInitial; i++) {
            lobby.put(0, "addZombie", i, zombieData[i].getX(), zombieData[i].getY());
            lobby.put(1, "addZombie", i, zombieData[i].getX(), zombieData[i].getY());
        }
        // Player 1
        lobby.put(0, 0, "move", playerData[0][0], playerData[0][1]);
        lobby.put(1, 0, "move", playerData[0][0], playerData[0][1]);
        lobby.put("playerHealth", 0, playerData[0][4]);
        lobby.put("playerHealth", 0, playerData[0][4]);
        // Player 2
        lobby.put(0, 1, "move", playerData[1][0], playerData[1][1]);
        lobby.put(1, 1, "move", playerData[1][0], playerData[1][1]);
        lobby.put("playerHealth", 1, playerData[1][4]);
        lobby.put("playerHealth", 1, playerData[1][4]);

        new Thread(new TickServer(lobby, playerData, playerDirection, zombieData, bulletData, maxHP)).start();
        new Thread(new zombieDataServer(lobby, 20, 3, 0, maxZombiesInitial, maxZombiesTotal, zombieData, playerData, bulletData)).start();
        state = "game";

    }

    private static void lobbyState() throws InterruptedException {
        for (int i = 0; i < maxNumberOfJoinPlayers; i++) {
            lobby.put("ServerExists"); // Lets the menu know that players can join now.
        }

        lobby.put("createID", nextID);
        while (true) {
            Object[] t = lobby.get(new ActualField("gotIt"), new ActualField(nextID));
            System.out.println("Server: Player " + numberOfJoinPlayers + " has joined");

            numberOfJoinPlayers++;
            if (numberOfJoinPlayers < maxNumberOfJoinPlayers) {
                nextID = numberOfJoinPlayers;
                lobby.put("createID", numberOfJoinPlayers);
                for (int i = 0; i < numberOfJoinPlayers; i++) {
                    lobby.put("#Players", numberOfJoinPlayers);
                }
            } else {
                for (int i = 0; i < numberOfJoinPlayers; i++) {
                    lobby.get(new ActualField("ReadyPressed"));
                }
                state = "initGame";
                break;
            }
        }
    }

    public static void createZombies(int maxZombies, int size, int acc, int id, int[][] playerData,
                                     int[][][] bulletData) {
        for (int i = 0; i < maxZombies; i++) {
            zombieDataServer.spawnLock(zombieData, i, size, acc, id, playerData, bulletData);
        }
        for (int i = 0; i < maxZombies; i++) {
            zombieData[i].setZombieData(zombieData);
        }
    }

}
