package zombie_Client;

import java.io.IOException;
import java.net.UnknownHostException;

import org.jspace.ActualField;
import org.jspace.FormalField;
import org.jspace.RemoteSpace;

public class ZombieData implements Runnable {
	private String URI = "tcp://localhost:31146/zombieSpace?keep";
	private RemoteSpace space;
	private int[][] zombieData;
	private int clientID;
	private int zombieID;
	private int interval;

	public ZombieData(int clientID, int zombieID, int interval, int[][] zombieData)
			throws UnknownHostException, IOException {
		this.clientID = clientID;
		this.zombieID = zombieID;
		this.interval = interval;
		this.zombieData = zombieData;
		space = new RemoteSpace(URI);
	}

	@Override
	public void run() {
		while (true) {
			for (int i = zombieID; i < zombieID + interval; i++) {
				try {
					Object[] t = space.getp(new ActualField(clientID), new ActualField(i),
							new ActualField("moveZombie"), new FormalField(Integer.class),
							new FormalField(Integer.class));
					if (t != null) {
						int x = (int) t[3];
						int y = (int) t[4];
						zombieData[i][0] = x;
						zombieData[i][1] = y;
					}
				} catch (InterruptedException e) {
				}
			}
		}

	}

	public RemoteSpace getSpace() {
		return space;
	}
}
