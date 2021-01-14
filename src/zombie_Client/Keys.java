package zombie_Client;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.net.UnknownHostException;

import org.jspace.RemoteSpace;

public class Keys extends KeyAdapter {

	private Client client;
	private String URI = "tcp://localhost:31146/playerInput?keep";
	private RemoteSpace space;
			

	public Keys(Client client) throws UnknownHostException, IOException {
		this.client = client;
		space =new RemoteSpace(URI);
	}

	public void keyPressed(KeyEvent e) {
		int key = e.getKeyCode();
		try {
			if (key == KeyEvent.VK_W) {
				space.put(client.getID(), "move", "up");
			}
			if (key == KeyEvent.VK_S) {
				space.put(client.getID(), "move", "down");
			}
			if (key == KeyEvent.VK_A) {
				space.put(client.getID(), "move", "left");
			}
			if (key == KeyEvent.VK_D) {
				space.put(client.getID(), "move", "right");
			}
			if (key == KeyEvent.VK_UP) {
				space.put(client.getID(), "bullet", "up");
			}
			if (key == KeyEvent.VK_DOWN) {
				space.put(client.getID(), "bullet", "down");
			}
			if (key == KeyEvent.VK_LEFT) {
				space.put(client.getID(), "bullet", "left");
			}
			if (key == KeyEvent.VK_RIGHT) {
				space.put(client.getID(), "bullet", "right");
			}

		} catch (InterruptedException e1) {
			e1.printStackTrace();
		}

	}

	public void keyReleased(KeyEvent e) {
		int key = e.getKeyCode();
		try {
			if (key == KeyEvent.VK_W) {
				space.put(client.getID(), "stop", "up");
			}

			if (key == KeyEvent.VK_S) {
				space.put(client.getID(), "stop", "down");
			}

			if (key == KeyEvent.VK_A) {
				space.put(client.getID(), "stop", "left");
			}

			if (key == KeyEvent.VK_D) {
				space.put(client.getID(), "stop", "right");
			}

		} catch (InterruptedException e1) {
			e1.printStackTrace();
		}

	}
}
