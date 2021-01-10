package zombie_Client;

import java.io.IOException;
import java.net.UnknownHostException;
import java.util.ArrayList;

import org.jspace.ActualField;
import org.jspace.FormalField;
import org.jspace.RemoteSpace;



public class GameData implements Runnable {
//	private String URI = "tcp://localhost:31146/lobby?keep";
	private String URI = "tcp://localhost:80/lobby?keep";
//	private String URI ="tcp://4.tcp.ngrok.io:15984/lobby?keep";
	private RemoteSpace lobby;
	private ArrayList<Player> player;
	private int id;

	public GameData(int id,ArrayList<Player> player) throws UnknownHostException, IOException {
		this.player = player;
		this.id=id;
		lobby = new RemoteSpace(URI);
		player.add(new Player(200,200,0));
		player.add(new Player(200,200,1));
	}

	@Override
	public void run() {
		while (true) {
			try {
				Object[] t = lobby.get(new ActualField(id),new FormalField(Integer.class), new ActualField("move"),
						new FormalField(Player.class));
				int index = (int) t[0];
				Player p = (Player) t[3];

				for (int i = 0; i < player.size(); i++) {
					if (player.get(i).getId() == index) {
						player.get(i).setX(p.getX());
						player.get(i).setY(p.getY());
						break;
					}
				}
			} catch (InterruptedException e) {
			}
		}

	}

}
