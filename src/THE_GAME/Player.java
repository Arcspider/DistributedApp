package THE_GAME;

import java.awt.Color;
import java.awt.Graphics;

public class Player extends GameObject {
    public Player(int x, int y, int id) {
        super(x, y, id);

    }

    public void tick() {
        this.x += velX;
        this.y += velY;
    }

    public void render(Graphics g) {
//		if(id == ID.Player) {
//			//Venter med det her til vi ved hvordan playere fungere sammen med server og klient.
//		}
//		if(id == ID.Player2) {
//			//Same. Man kunne sætte forskellige farver her. 
//		}
        g.setColor(Color.BLUE);
        g.fillRect(x, y, 24, 24);
    }

}
