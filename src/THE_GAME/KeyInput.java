package THE_GAME;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class KeyInput extends KeyAdapter{
	
	private Handler handler;
	private boolean pUP;
	private boolean pDOWN;
	private boolean pLEFT;
	private boolean pRIGHT;
	
	public KeyInput(Handler handler) {
		this.handler = handler;
	}
	
	public void keyPressed(KeyEvent e) {
		int key = e.getKeyCode();
		
		for(int i = 0; i < handler.object.size(); i++) {
			GameObject tempObject = handler.object.get(i);
			
			if(tempObject.getId() == ID.Player) {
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
		}
	}
	
	public void keyReleased(KeyEvent e) {
		int key = e.getKeyCode();
		
		for(int i = 0; i < handler.object.size(); i++) {
			GameObject tempObject = handler.object.get(i);
			
			if(tempObject.getId() == ID.Player) {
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
