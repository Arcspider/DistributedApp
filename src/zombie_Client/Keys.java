package zombie_Client;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import org.jspace.RemoteSpace;

public class Keys extends KeyAdapter{

	private Client client;
	private RemoteSpace toServer;

	public Keys(RemoteSpace toServer, Client client) {
		 this.client = client;
	     this.toServer = toServer;
	    }

	    public void keyPressed(KeyEvent e) {
	        int key = e.getKeyCode();
	        try {

	            if (key == KeyEvent.VK_W) {
	                toServer.put(client.getID(), "move", "up");
	            }

	            if (key == KeyEvent.VK_S) {
	                toServer.put(client.getID(), "move", "down");
	            }

	            if (key == KeyEvent.VK_A) {
	                toServer.put(client.getID(), "move", "left");
	            }

	            if (key == KeyEvent.VK_D) {
	                toServer.put(client.getID(), "move", "right");
	            }


	        } catch (InterruptedException e1) {
	            e1.printStackTrace();
	        }

	    }

	    public void keyReleased(KeyEvent e) {
	        int key = e.getKeyCode();
	        try {
	            if (key == KeyEvent.VK_W) {
	                toServer.put(client.getID(), "stop", "up");
	            }

	            if (key == KeyEvent.VK_S) {
	                toServer.put(client.getID(), "stop", "down");
	            }

	            if (key == KeyEvent.VK_A) {
	                toServer.put(client.getID(), "stop", "left");
	            }

	            if (key == KeyEvent.VK_D) {
	                toServer.put(client.getID(), "stop", "right");
	            }


	        } catch (InterruptedException e1) {
	            e1.printStackTrace();
	        }

	    }
	}
