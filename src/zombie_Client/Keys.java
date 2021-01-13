package zombie_Client;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import org.jspace.RemoteSpace;

public class Keys extends KeyAdapter {

	private Client client;
	private RemoteSpace toServer;

	public Keys(RemoteSpace toServer, Client client) {
		this.client = client;
		this.toServer = toServer;
	}

	public void keyPressed(KeyEvent e) {
		int key = e.getKeyCode();
		try {
			switch (key) {
			case (KeyEvent.VK_W):
				toServer.put(client.getID(), "move", "up");
				break;
			case (KeyEvent.VK_S):
				toServer.put(client.getID(), "move", "down");
				break;
			case (KeyEvent.VK_A):
				toServer.put(client.getID(), "move", "left");
				break;
			case (KeyEvent.VK_D):
				toServer.put(client.getID(), "move", "right");
				break;
			case (KeyEvent.VK_UP):
				toServer.put(client.getID(), "bullet", "up");
				break;
			case (KeyEvent.VK_DOWN):
				toServer.put(client.getID(), "bullet", "down");
				break;
			case (KeyEvent.VK_LEFT):
				toServer.put(client.getID(), "bullet", "left");
				break;
			case (KeyEvent.VK_RIGHT):
				toServer.put(client.getID(), "bullet", "right");
				break;
			}

		} catch (InterruptedException e1) {
			e1.printStackTrace();
		}

	}

	public void keyReleased(KeyEvent e) {
		int key = e.getKeyCode();
		try {
			switch (key) {
			case (KeyEvent.VK_W):
				toServer.put(client.getID(), "stop", "up");
			case (KeyEvent.VK_S):
				toServer.put(client.getID(), "stop", "down");
			case (KeyEvent.VK_A):
				toServer.put(client.getID(), "stop", "left");
			case (KeyEvent.VK_D):
				toServer.put(client.getID(), "stop", "right");
			}
		} catch (InterruptedException e1) {
			e1.printStackTrace();
		}

	}
}
