package zombie_Client;

import org.jspace.FormalField;
import org.jspace.SequentialSpace;
import org.jspace.Space;

import java.awt.*;
import java.io.IOException;
import java.net.UnknownHostException;
import java.util.ArrayList;

public class HandlerPlayer {
    Client client;
    Space fromServer;
    Space toRender;
    private ArrayList<Player> player;


    public HandlerPlayer(ArrayList<Player> player, Client client) throws UnknownHostException, IOException {
        this.client = client;
        this.player = player;
    }

    public void render(Graphics g) throws InterruptedException {
        for (int i = 0; i < player.size(); i++) {
            if (player.get(i).getId() == 0) {
                player.get(i).setColor(Color.RED);
            }
            player.get(i).render(g);
        }
    }
}
