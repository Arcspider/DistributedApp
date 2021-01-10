package zombie_Client;

import java.awt.Color;
import java.awt.Graphics;


public class Player extends GameObject {
    int WIDTH = 980, HEIGHT = WIDTH / 12 * 9;
    private boolean pUP, pDOWN, pLEFT, pRIGHT;
    private Color color = Color.WHITE;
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

        g.setColor(color);
        g.fillRect(x, y, 24, 24);
        //System.out.println("Drawn square at: " + x + " " + y);
    }

    public void setDirection(String direction,boolean val) {
        if(direction == "up") pUP = val;
        if(direction == "down") pDOWN = val;
        if(direction == "left") pLEFT = val;
        if(direction == "right") pRIGHT = val;

    }
    public boolean getDirection(String direction) {
        if(direction == "up") return pUP;
        if(direction == "down") return pDOWN;
        if(direction == "left") return pLEFT;
        if(direction == "right") return pRIGHT;
        return false;
    }
    public void setColor (Color color) {
        this.color = color;
    }
}
