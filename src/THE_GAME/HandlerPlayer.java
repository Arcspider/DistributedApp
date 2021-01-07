package THE_GAME;

import java.awt.Graphics;
import java.util.LinkedList;

import org.jspace.FormalField;
import org.jspace.SequentialSpace;
import org.jspace.Space;

public class HandlerPlayer {
	
	//Kan evt. erstattes med et ToupleSpace. 
	LinkedList<GameObject> object = new LinkedList<GameObject>();
	
	Space objects = new SequentialSpace();
	
	//Denne metode looper igennem alle game objects. Kan evt. erstattes med tuples i et TupleSpace. 
	public void tick() {
		for(int i = 0; i < object.size(); i++) {
			GameObject tempObject = object.get(i);
			
			tempObject.tick();
		}
	}
	public void tick2() throws InterruptedException {
		Object[] tempObjects = objects.query(new FormalField(Player.class));
		GameObject temp = (GameObject) tempObjects[0];
		
		temp.tick();
	}
	
	public void render(Graphics g) {
		for(int i = 0; i < object.size(); i++) {
			GameObject tempObject = object.get(i);
			
			tempObject.render(g);
		}
	}
	public void render2(Graphics g) throws InterruptedException {
		Object[] tempObjects = objects.query(new FormalField(Player.class));
		GameObject temp = (GameObject) tempObjects[0];
		
		temp.render(g);
	}
	
	public void addObject(GameObject object) {
		this.object.add(object); //Good naming I know.
	}
	
	public void removeObject(GameObject object) {
		this.object.remove(object);
	}

}
