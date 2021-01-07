package THE_GAME;

import java.io.IOException;
import java.net.UnknownHostException;

import org.jspace.ActualField;
import org.jspace.FormalField;
import org.jspace.RemoteSpace;

public class Client {
	private int port = 31145;
	private String URI = "tcp://localhost:31145/lobby?keep";
	private RemoteSpace lobby;
	private String id;
	
	
	public Client() {
		
	}
	
	public void joinGame()  {
		try {
			lobby = new RemoteSpace(URI);
		
		Object[] t;
		try {
			t = lobby.get(new ActualField("getID"),new ActualField("server"),new FormalField(String.class));
		id = (String) t[2];
		lobby.put("server",id,"hasID");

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
		
}	public String getID() {
			return id;
		}
	
}