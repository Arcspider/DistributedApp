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
	private int id;
	

	public void joinGame()  {
		try {
			lobby = new RemoteSpace(URI);
		
		Object[] t;
		try {
			t = lobby.get(new ActualField("createID"),new FormalField(Integer.class));
		id = (int) t[1];
		lobby.put("gotID",id);
		lobby.put(id, "move", new Player(200,200,id));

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
		
}	public int getID() {
			return id;
		}
	
}