package zombie_Client;

import java.awt.*;

public class HandlerPlayer {
	Client client;
	private int[][] player;

	public HandlerPlayer(int[][] playerData, Client client) {
		this.client = client;
		this.player = playerData;
	}

	public void render(Graphics g) {
		for (int i = 0; i < player.length; i++) {
			g.setColor(Color.BLUE);
			g.fillRect(player[i][0], player[i][1], 24, 24);
		}
	}
}
