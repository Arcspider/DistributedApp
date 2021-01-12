package THE_GAME;

import java.awt.Color;
import java.awt.Graphics;

public class Player extends GameObject {
	private int width = 24, height = width;
	public Player(int x, int y, ID id) {
		super(x,y,id);
		this.HP = 100;
	}
	
	public void tick() {
		x += velX;
		y += velY;
	}
	
	public void render(Graphics g) {
		if(id == ID.Player) {
			//Venter med det her til vi ved hvordan playere fungere sammen med server og klient.
		}
		if(id == ID.Player2) {
			//Same. Man kunne sætte forskellige farver her. 
		}
		g.setColor(Color.BLUE);
		g.fillRect((int)x, (int)y, width, height);
	}
	public int getWidth(){
		return width;
	}
	public int getHeight(){
		return height;
	}

}
