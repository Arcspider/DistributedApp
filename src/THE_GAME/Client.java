package THE_GAME;

import java.io.IOException;
import java.net.UnknownHostException;

import org.jspace.ActualField;
import org.jspace.RemoteSpace;

public class Client {
	private static String uriLobby = "tcp://localhost:31145/lobby?keep";
	private static String uriGame = "tcp://localhost:31145/game?keep";
	public static void main(String[] args) throws UnknownHostException, IOException, InterruptedException {
		System.out.println("Connecting");
		RemoteSpace lobby = new RemoteSpace(uriLobby);
		RemoteSpace game = new RemoteSpace(uriGame);
		System.out.println("ready");
		lobby.put("ready");
		lobby.query(new ActualField("game"));
		System.out.println("game");
	}
}
