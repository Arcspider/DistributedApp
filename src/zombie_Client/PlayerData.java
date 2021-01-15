package zombie_Client;

import java.io.IOException;
import java.net.UnknownHostException;
import java.util.ArrayList;

import org.jspace.ActualField;
import org.jspace.FormalField;
import org.jspace.RemoteSpace;



public class PlayerData implements Runnable {
	private String URI = "tcp://localhost:31146/playerSpace?keep";
//	private String URI = "tcp://localhost:80/lobby?keep";
//	private String URI = "tcp://2.tcp.ngrok.io:12224/lobby?keep";
	private RemoteSpace space;

	private int id;
	private int[][] player;

	public PlayerData(int id,int[][] player) throws UnknownHostException, IOException {
		this.player = player;
		this.id=id;
		space = new RemoteSpace(URI);
	}

	@Override
	public void run() {
		while (true) {
			try {
				Object[] t = space.get(new ActualField(id),new FormalField(Integer.class), new ActualField("move"),new FormalField(Integer.class),new FormalField(Integer.class));
				int id = (int) t[1];
				int x = (int) t[3];
				int y = (int) t[4];
				player[id][0]=x;
				player[id][1]=y;

			} catch (InterruptedException e) {
			}
		}

	}

}
