package THE_GAME;

import org.jspace.ActualField;
import org.jspace.FormalField;
import org.jspace.SequentialSpace;
import org.jspace.Space;
import org.jspace.SpaceRepository;

public class Server implements Runnable {
	private String URI = "tcp://localhost:31145/?keep";
	private SpaceRepository repository = new SpaceRepository();
	private Space lobbySpace = new SequentialSpace();
	private int numberOfJoinPlayers = 0;
	private int maxNumberOfJoinPlayers = 2;
	private String nextID = "p0";

	public Server() {

	}

	public void run() {
		repository.add("lobby", lobbySpace);

		repository.addGate(URI);
		try {
			lobby();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public void lobby() throws InterruptedException {
		lobbySpace.put("getID", "server", nextID);
		while (true) {
			Object[] t = lobbySpace.get(new ActualField("server"), new FormalField(String.class),
					new FormalField(String.class));
			System.out.println("server: hey");
			if (nextID.equals(t[1] + "") && "hasID".equals(t[2] + "")) {
				numberOfJoinPlayers++;
				System.out.println("Server: Player" + numberOfJoinPlayers + " has join");
				if (numberOfJoinPlayers < maxNumberOfJoinPlayers) {
					nextID = "p" + (numberOfJoinPlayers);
					lobbySpace.put("getID", "server", "p" + (numberOfJoinPlayers));

				} else {
					for (int i = 0; i < numberOfJoinPlayers; i++) {
						lobbySpace.put("p" + i, "go", numberOfJoinPlayers);
					}
				}
			}
		}
	}
}
