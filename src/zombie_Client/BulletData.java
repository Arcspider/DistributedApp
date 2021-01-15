package zombie_Client;

import java.io.IOException;
import java.net.UnknownHostException;

import org.jspace.ActualField;
import org.jspace.FormalField;
import org.jspace.RemoteSpace;

public class BulletData implements Runnable {

	private String URI = "tcp://localhost:31146/bulletSpace?keep";
	private RemoteSpace space;
	private int[][][] bulletData;
	private int clientID;

	public BulletData(int clientID, int[][][] bulletData) throws UnknownHostException, IOException {
		this.clientID = clientID;
		this.bulletData = bulletData;
		space = new RemoteSpace(URI);
	}

	@Override
	public void run() {
		while (true) {
			try {
				Object[] t = space.get(new ActualField(clientID), new FormalField(Integer.class),
						new FormalField(Integer.class), new ActualField("moveBullet"), new FormalField(Integer.class),
						new FormalField(Integer.class),new FormalField(Integer.class));
				int playerID = (int) t[1];
				int bulletID = (int) t[2];
				int x = (int) t[4];
				int y = (int) t[5];
				int bool = (int) t[6]; 
				bulletData[playerID][bulletID][0] = x;
				bulletData[playerID][bulletID][1] = y;
				bulletData[playerID][bulletID][2] = bool;
			} catch (InterruptedException e) {
			}
		}

	}
}
