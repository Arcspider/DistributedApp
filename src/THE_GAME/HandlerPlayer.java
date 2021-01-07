package THE_GAME;

import java.awt.Graphics;
import java.util.LinkedList;

public class HandlerPlayer {
	
	//Kan evt. erstattes med et ToupleSpace. 
	LinkedList<GameObject> object = new LinkedList<GameObject>();
	
	//Denne metode looper igennem alle game objects. Kan evt. erstattes med tuples i et TupleSpace. 
	public void tick() {
		for(int i = 0; i < object.size(); i++) {
			GameObject tempObject = object.get(i);
			
			tempObject.tick();
		}
	}
	
	public void render(Graphics g) {
		for(int i = 0; i < object.size(); i++) {
			GameObject tempObject = object.get(i);
			
			tempObject.render(g);
		}
	}
	
	public void addObject(GameObject object) {
		this.object.add(object); //Good naming I know.
	}
	
	public void removeObject(GameObject object) {
		this.object.remove(object);
	}

}
