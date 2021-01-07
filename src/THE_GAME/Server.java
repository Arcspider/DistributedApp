package THE_GAME;

import org.jspace.ActualField;
import org.jspace.SequentialSpace;
import org.jspace.Space;
import org.jspace.SpaceRepository;

public class Server {
	private static String uri = "tcp://localhost:31145/?keep";

	public static void main(String[] args) throws InterruptedException {
		
		SpaceRepository repository = new SpaceRepository();
		Space lobby = new SequentialSpace();
		Space game = new SequentialSpace();
		repository.add("lobby",lobby);
		repository.add("game", game);
		repository.addGate(uri);
		System.out.println("server up");
		int number = 0;
		while(number<2) {
		lobby.get(new ActualField("ready"));
		number++;
		}
		lobby.put("game");
	}
}
