package THE_GAME;

import java.awt.Color;
import java.awt.Graphics;
import java.util.Random;

public class Player extends GameObject {
	int WIDTH = 980, HEIGHT = WIDTH / 12 * 9;
	private boolean pUP, pDOWN, pLEFT, pRIGHT;
    public Player(int x, int y, int id) {
        super(x, y, id);
        pUP = pDOWN = pLEFT = pRIGHT = false;
    }

    public void tick() {
    	if(!(x+velX >= WIDTH - 36) && !(x+velX <= 0)) {
        x += velX;
    	}
    	if(!(y+velY >= HEIGHT - 60) && !(y+velY <= 0)) {
        y += velY;
    	}
    }

    public void render(Graphics g) {

        g.setColor(Color.BLUE);
        g.fillRect(x, y, 24, 24);
        //System.out.println("Drawn square at: " + x + " " + y);
    }
    
    public void setDirection(String id,boolean val) {
    	if(id == "up") pUP = val;
    	if(id == "down") pDOWN = val;
    	if(id == "left") pLEFT = val;
    	if(id == "right") pRIGHT = val;
    	
    }
    public boolean getDirection(String id) {
    	if(id == "up") return pUP;
    	if(id == "down") return pDOWN;
    	if(id == "left") return pLEFT;
    	if(id == "right") return pRIGHT;
    	return false;
    }

}
