package THE_GAME;

import java.io.IOException;
import java.net.UnknownHostException;

import org.jspace.ActualField;
import org.jspace.FormalField;
import org.jspace.RemoteSpace;

public class Client {
	private String URI = "tcp://localhost:31145/game?keep";
	private RemoteSpace game;
	private String id;
	
	
	
	public void joinGame()  {
		try {
			game = new RemoteSpace(URI);
		
		Object[] t;
		try {
			t = game.get(new ActualField("getID"),new ActualField("server"),new FormalField(String.class));
		id = (String) t[2];
		game.put("server",id,"hasID");
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		} catch (UnknownHostException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
	}
	
}
}