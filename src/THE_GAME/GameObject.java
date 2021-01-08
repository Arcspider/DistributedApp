package THE_GAME;

import java.awt.Graphics;

public abstract class GameObject {
	
	protected int x, y;
	protected String id;
	protected int velX, velY;
	
	public GameObject(int x, int y, String string) {
		this.x = x;
		this.y = y;
		this.id = string;
	}

	public abstract void tick();
	public abstract void render(Graphics g);
	
	public void setX(int x) {
		this.x = x;
	}
	public void setY(int y) {
		this.y = y;
	}
	public int getX() {
		return x;
	}
	public int getY() {
		return y;
	}
	public String getId() {
		return id;
	}
	public void setVelX(int velX) {
		this.velX = velX;
	}
	public void setVelY(int velY) {
		this.velY = velY;
	}
	public int getVelX() {
		return velX;
	}
	public int getVelY() {
		return velY;
	}

	public void dx(int x) {
		this.x += x;
	}
	public void dy(int y) {
		this.y += y;
	}

}
