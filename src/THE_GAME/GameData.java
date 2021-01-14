package THE_GAME;

import java.io.IOException;
import java.net.UnknownHostException;
import java.util.ArrayList;

import org.jspace.ActualField;
import org.jspace.FormalField;
import org.jspace.RemoteSpace;
import org.jspace.Space;


public class GameData implements Runnable{
	private String URI = "tcp://localhost:31145/lobby?keep";
	private RemoteSpace lobby;
	private ArrayList<Player> player;
	public GameData(ArrayList<Player> player) throws UnknownHostException, IOException {
		this.player = player; 
		lobby = new RemoteSpace(URI);
	}
	
	public void run() {
		while(true) {
			try {
				Object [] t = lobby.get(new FormalField(Integer.class),new ActualField("move"),new FormalField(Player.class));
			int index = (int)t[0];
			
			for(int i = 0; i<player.size(); i++){
				if (player.get(i).getId() == index ) {
					player.remove(i);
					break;
				}	
			}
			player.add((Player) t[2]);
			} catch (InterruptedException e) {
			}
		}
		
	}

}
