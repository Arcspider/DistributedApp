package THE_GAME;

import org.jspace.ActualField;
import org.jspace.FormalField;
import org.jspace.SequentialSpace;
import org.jspace.Space;
import org.jspace.SpaceRepository;

public class Server implements Runnable {
	private String URI =  "tcp://localhost:31145/?keep";
	private SpaceRepository repository = new SpaceRepository();
	private Space game = new SequentialSpace();;
	private int numberOfJoinPlayers = 0;
	private int maxNumberOfJoinPlayers = 4;
	private String nextID = "p0";
	public Server() {
		
	}
	
	public void run() {
		repository.add("game", game);
		repository.addGate(URI);
		try {
			game.put("getID","server",nextID);
			while(true) {
				Object[] t = game.get(new ActualField("server"),new FormalField(String.class),new FormalField(String.class));
				System.out.println("server: hey");
				if(nextID.equals(t[1]+"") && "hasID".equals(t[2]+"")) {
					numberOfJoinPlayers++;
					System.out.println("Server: Player" + numberOfJoinPlayers + " has join");
					if(numberOfJoinPlayers < maxNumberOfJoinPlayers) {
						game.put("getID","server","p"+(numberOfJoinPlayers));
					}
				}
			}
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
