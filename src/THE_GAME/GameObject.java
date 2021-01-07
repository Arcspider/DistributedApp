package THE_GAME;

import java.awt.Graphics;

public abstract class GameObject {
	
	protected float x;
	protected float y;
	protected ID id;
	protected float velX;
	protected float velY;
	protected int HP = 0;
	
	public GameObject(int x, int y, ID id) {
		this.x = x;
		this.y = y;
		this.id = id;
	}
	
	public abstract void tick();
	public abstract void render(Graphics g);
	
	public void setX(float x) {
		this.x = x;
	}
	public void setY(int y) {
		this.y = y;
	}
	public float getX() {
		return x;
	}
	public float getY() {
		return y;
	}
	public void setId(ID id) {
		this.id = id;
	}
	public ID getId() {
		return id;
	}
	public void setVelX(float velX) {
		this.velX = velX;
	}
	public void setVelY(float velY) {
		this.velY = velY;
	}
	public void attacked (){
		HP--;
		System.out.println(""+HP);
	}
	public int getHP(){
		return HP;
	}

}
