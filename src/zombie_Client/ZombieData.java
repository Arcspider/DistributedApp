package zombie_Client;

import java.io.IOException;
import java.net.UnknownHostException;

import org.jspace.ActualField;
import org.jspace.FormalField;
import org.jspace.RemoteSpace;

public class ZombieData implements Runnable{
	private String URI = "tcp://localhost:31146/lobby?keep";
	private RemoteSpace space;
	private int[][] zombieData;
	private int clientID;
	private int zombieID;
	
	public ZombieData(int clientID,int zombieID, int[][] zombieData) throws UnknownHostException, IOException {
		this.clientID = clientID;
		this.zombieID = zombieID;
		this.zombieData = zombieData;
		space = new RemoteSpace(URI);
	}

	@Override
	public void run() {
		while (true) {
			try {
				Object[] t = space.get(new ActualField(clientID),new ActualField(zombieID), new ActualField("moveZombie"),new FormalField(Integer.class),new FormalField(Integer.class));
				int x = (int) t[3];
				int y = (int) t[4];
				zombieData[zombieID][0]=x;
				zombieData[zombieID][1]=y;	
			} catch (InterruptedException e) { 
			}
		}
		
	}
	public RemoteSpace getSpace() {
		return space;
	}
}
