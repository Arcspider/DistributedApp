package THE_GAME;

import org.jspace.ActualField;
import org.jspace.FormalField;
import org.jspace.SequentialSpace;
import org.jspace.Space;

import java.awt.*;
import java.io.IOException;
import java.net.UnknownHostException;

public class HandlerPlayer {
    Client client;
    Space fromServer;
    Space toRender;

    public HandlerPlayer(Space fromServer, Client client) throws UnknownHostException, IOException {
        this.fromServer = fromServer;
        this.client = client;
        toRender = new SequentialSpace();
    }


    public void render2(Graphics g) throws InterruptedException {
        Object[] tempObjects = fromServer.queryp(new FormalField(Player.class), new FormalField(Integer.class));

        if (tempObjects != null) {
            GameObject temp = (GameObject) tempObjects[0];
            temp.render(g);

        }

    }


    public void render(Graphics g) throws InterruptedException {
        System.out.println("Render call");
        Object[] jobs = fromServer.queryp(new FormalField(Integer.class), new ActualField("move"),
                new FormalField(Player.class));

        if (jobs != null) {
            // This only works with 1 player(and no other entities) right now.
            GameObject entity = (GameObject) jobs[2];

            entity.render(g);


            // We don't have the object to move, but we have a client, the command and the
            // position.

        } else {
//            System.out.println("handler: no");
        }

    }
}
