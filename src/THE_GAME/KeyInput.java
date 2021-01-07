package THE_GAME;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import org.jspace.FormalField;

public class KeyInput extends KeyAdapter{
	
	private HandlerPlayer handlerPlayer;
	private boolean pUP;
	private boolean pDOWN;
	private boolean pLEFT;
	private boolean pRIGHT;
	private Client client; 
	
	public KeyInput(HandlerPlayer handlerPlayer,Client client) {
		this.handlerPlayer = handlerPlayer;
		this.client = client;
	}
	
	public void keyPressed(KeyEvent e) {
		int key = e.getKeyCode();
		try {
		
		Object[] tempObjects;
		tempObjects = handlerPlayer.objects.query(new FormalField(Player.class));
		
		GameObject tempObject = (GameObject) tempObjects[0];
			
			if(tempObject.getId().equals(client.getID()) ) {
				//key events for player1 
				
				if(key == KeyEvent.VK_W) {
					pUP = true;
					tempObject.setVelY(-3);
				}
				
				if(key == KeyEvent.VK_S) {
					tempObject.setVelY(3);
				}
				
				if(key == KeyEvent.VK_A) {
					tempObject.setVelX(-3);
				}
				
				if(key == KeyEvent.VK_D) {
					tempObject.setVelX(3);
				}
				
			}
			} catch (InterruptedException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		
		
	}
	
	public void keyReleased(KeyEvent e) {
		int key = e.getKeyCode();
		
		for(int i = 0; i < handlerPlayer.object.size(); i++) {
			GameObject tempObject = handlerPlayer.object.get(i);
			
			if(tempObject.getId().equals(client.getID())) {
				if(key == KeyEvent.VK_W) {
					pUP = false;
					if(pDOWN) {
						tempObject.setVelY(3);
					} else {
						tempObject.setVelY(0);
					}
				}
				if(key == KeyEvent.VK_S) {
					pDOWN = false;
					if(pUP) {
						tempObject.setVelY(-3);
					} else {
						tempObject.setVelY(0);
					}
				}
				if(key == KeyEvent.VK_A) {
					pLEFT = false;
					if(pRIGHT) {
						tempObject.setVelX(3);
					} else {
						tempObject.setVelX(0);
					}
					
				}
				if(key == KeyEvent.VK_D) {
					pRIGHT = false;
					if(pLEFT) {
						tempObject.setVelX(-3);
					} else {
						tempObject.setVelX(0);
					}
				}
			}
		}
	}
}
