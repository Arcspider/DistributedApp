package THE_GAME;

import java.awt.Color;
import java.awt.Graphics;

public class Player extends GameObject {
	public Player(int x, int y, int id) {
		super(x,y,id);
		
	}
	
	public void tick() {
		x += this.getVelX();
		y += this.getVelY();
	}
	
	public void render(Graphics g) {
		g.setColor(Color.BLUE);
		g.fillRect(x, y, 24, 24);
	}

}
