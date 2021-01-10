package zombie_Client;

import org.jspace.Space;

import java.awt.*;
import java.io.IOException;
import java.net.UnknownHostException;
import java.util.ArrayList;

public class HandlerPlayer {
	Client client;
	Space fromServer;
	Space toRender;
	private int[][] player;

	public HandlerPlayer(int[][] playerData, Client client) throws UnknownHostException, IOException {
		this.client = client;
		this.player = playerData;
	}

	public void render(Graphics g) throws InterruptedException {
			for (int i = 0; i < player.length; i++) {
				 g.setColor(Color.BLUE);
			     g.fillRect(player[i][0], player[i][1], 24, 24);
			}
	}
}
