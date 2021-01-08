package THE_GAME;

import java.awt.Graphics;
import java.io.IOException;
import java.net.UnknownHostException;
import java.util.LinkedList;

import org.jspace.FormalField;
import org.jspace.RemoteSpace;
import org.jspace.SequentialSpace;
import org.jspace.Space;

public class HandlerPlayer {
	
	private String URI = "tcp://localhost:31145/lobby?keep";
	Space objects;

	public HandlerPlayer() throws UnknownHostException, IOException {
		objects = new RemoteSpace(URI);

	}
	
	//Kan evt. erstattes med et ToupleSpace. 
	//LinkedList<GameObject> object = new LinkedList<GameObject>();
	
//	Space objects = new SequentialSpace();
	
	//Denne metode looper igennem alle game objects. Kan evt. erstattes med tuples i et TupleSpace. 
//	public void tick() {
//		for(int i = 0; i < object.size(); i++) {
//			GameObject tempObject = object.get(i);
//			
//			tempObject.tick();
//		}
//	}
	public void tick() throws InterruptedException {
		Object[] tempObjects = objects.queryp(new FormalField(Player.class),new FormalField(String.class));
		if (tempObjects != null){
		GameObject temp = (GameObject) tempObjects[0];
		temp.tick();
		}

	}
	
//	public void render(Graphics g) {
//		for(int i = 0; i < object.size(); i++) {
//			GameObject tempObject = object.get(i);
//			
//			tempObject.render(g);
//		}
//	}
	public void render(Graphics g) throws InterruptedException {
		Object[] tempObjects = objects.query(new FormalField(Player.class),new FormalField(String.class));
		GameObject temp = (GameObject) tempObjects[0];
		
		temp.render(g);
	}
	
//	public void addObject(GameObject object) {
//		this.object.add(object); //Good naming I know.
//	}
	
//	public void removeObject(GameObject object) {
//		this.object.remove(object);
//	}

}
