package THE_GAME;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import org.jspace.ActualField;
import org.jspace.FormalField;

public class KeyInput extends KeyAdapter {

	private HandlerPlayer handlerPlayer;
	private boolean pUP;
	private boolean pDOWN;
	private boolean pLEFT;
	private boolean pRIGHT;
	private Client client;
	private int x,y;

	public KeyInput(HandlerPlayer handlerPlayer, Client client) {
		this.handlerPlayer = handlerPlayer;
		this.client = client;
	}

	public void keyPressed(KeyEvent e) {
		int key = e.getKeyCode();
		try {

			Object[] tempObjects;
			tempObjects = handlerPlayer.objects.get(new FormalField(Player.class),new ActualField(client.getID()));
			System.out.println("test");
			GameObject tempObject = (GameObject) tempObjects[0];
// Når man bruger online versionen, så opdateres tick() ikke
			if (tempObject.getId().equals(client.getID())) {
				// key events for player1

				if (key == KeyEvent.VK_W) {
					pUP = true;
					tempObject.setVelY(-3);
				}

				if (key == KeyEvent.VK_S) {
					pDOWN = true;
					tempObject.setVelY(3);
				}

				if (key == KeyEvent.VK_A) {
					pLEFT = true;
					tempObject.setVelX(-3);
				}

				if (key == KeyEvent.VK_D) {
					pRIGHT = true;
					tempObject.setVelX(3);
				}

			}

			handlerPlayer.objects.put(tempObject,client.getID());

		} catch (InterruptedException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}

	}

	public void keyReleased(KeyEvent e) {
		int key = e.getKeyCode();
		try {

			Object[] tempObjects;
			tempObjects = handlerPlayer.objects.get(new FormalField(Player.class),new ActualField(client.getID()));

			GameObject tempObject = (GameObject) tempObjects[0];

			if (tempObject.getId().equals(client.getID())) {
				if (key == KeyEvent.VK_W) {
					pUP = false;
					if (pDOWN) {
						tempObject.setVelY(3);
					} else {
						tempObject.setVelY(0);
					}
				}
				if (key == KeyEvent.VK_S) {
					pDOWN = false;
					if (pUP) {
						tempObject.setVelY(-3);
					} else {
						tempObject.setVelY(0);
					}
				}
				if (key == KeyEvent.VK_A) {
					pLEFT = false;
					if (pRIGHT) {
						tempObject.setVelX(3);
					} else {
						tempObject.setVelX(0);
					}

				}
				if (key == KeyEvent.VK_D) {
					pRIGHT = false;
					if (pLEFT) {
						tempObject.setVelX(-3);
					} else {
						tempObject.setVelX(0);
					}
				}
			}
			handlerPlayer.objects.put(tempObject,client.getID());
		} catch (InterruptedException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
	}
}
