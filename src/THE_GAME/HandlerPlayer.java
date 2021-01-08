package THE_GAME;

import java.awt.Graphics;
import java.io.IOException;
import java.net.UnknownHostException;

import org.jspace.ActualField;
import org.jspace.FormalField;
import org.jspace.SequentialSpace;
import org.jspace.Space;

public class HandlerPlayer {
	Client client;
	Space fromServer;
	Space toRender;

	public HandlerPlayer(Space fromServer, Client client) throws UnknownHostException, IOException {
		this.fromServer = fromServer;
		this.client = client;
		toRender = new SequentialSpace();
	}

	public void render(Graphics g) throws InterruptedException {
		Object[] jobs = fromServer.getp(new FormalField(Integer.class), new ActualField("move"),
				new FormalField(Integer.class), new FormalField(Integer.class));
		if (jobs != null) {
			// This only works with 1 player(and no other entities) right now.
			GameObject entity = new Player((int) jobs[1], (int) jobs[2], (int) jobs[0]);
			
			toRender.put("renderThis",entity);
			
			entity.render(g);
			
			
			// We don't have the object to move, but we have a client, the command and the
			// position.

		}

	}
}
