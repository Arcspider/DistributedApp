package zombie_Client;

import java.io.IOException;
import java.net.UnknownHostException;

import org.jspace.ActualField;
import org.jspace.FormalField;
import org.jspace.RemoteSpace;


public class Client {
    	private String URI = "tcp://localhost:31146/lobby?keep";
//    private String URI = "tcp://localhost:80/lobby?keep";
//    	private String URI = "tcp://2.tcp.ngrok.io:12224/lobby?keep";
    private RemoteSpace lobby;
    private int id;
    
    public void createMenu() throws UnknownHostException, IOException, InterruptedException {
    	id = -1;
    	new Game(this);
    }

    public void joinGame() throws UnknownHostException, IOException, InterruptedException {
        System.out.println("Client: joinGame");
        lobby = new RemoteSpace(URI);

        Object[] t = lobby.get(new ActualField("createID"), new FormalField(Integer.class));
        id = (int) t[1];
        System.out.println("Client: " + id);
        lobby.put("gotIt", id);
        System.out.println("Client: getID");

        lobby.get(new ActualField("beginGame"));
        
        System.out.println("Client: beginGame");

        //new Game(this);
        lobby.put("playerJoined", true);
    }

    public int getID() {
        return id;
    }

}
