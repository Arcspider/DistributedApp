package zombie_Server;

import java.lang.reflect.Array;

import org.jspace.ActualField;
import org.jspace.FormalField;
import org.jspace.Space;

public class ServerBullet implements Runnable {
	private Space space;
	private int[][][] bulletData;
	private int[][] playerData;
	private static int bSpeed = 7;

	public ServerBullet(Space space,int[][] playerData, int[][][] bulletData){
		this.space = space;
		this.bulletData = bulletData;
		this.playerData = playerData;
	}

	public void run() {
		while (true) {
			Object[] player = null;
			try {
				player = space.getp(new FormalField(Integer.class), new ActualField("bullet"),
						new FormalField(String.class));
			} catch (InterruptedException e) {
			}
			if (player != null) {
				int id = (int) player[0];
//            System.out.println("lobby test: 0:" + player[0] +", 1: " + player[1] + ", 2: "+  player[2]);
				switch (player[2] + "") {
				case ("left"):
					for (int j = 0; j < bulletData[id].length; j++) {
						if (bulletData[id][j][4] == 0) {
							bulletData[id][j][4] = 1;
							bulletData[id][j][0] = Array.getInt(playerData[id],0)+12;
							bulletData[id][j][1] = Array.getInt(playerData[id],1)+12;
							bulletData[id][j][2] = -bSpeed;
							bulletData[id][j][3] = 0;
							break;
						}
					}

					break;
				case ("right"):
					for (int j = 0; j < bulletData[id].length; j++) {
						if (bulletData[id][j][4] == 0) {
							bulletData[id][j][4] = 1;
							bulletData[id][j][0] =Array.getInt(playerData[id],0)+12;
							bulletData[id][j][1] = Array.getInt(playerData[id],1)+12;
							bulletData[id][j][2] = bSpeed;
							bulletData[id][j][3] = 0;
							break;
						}
					}

					break;
				case ("up"):

					for (int j = 0; j < bulletData[id].length; j++) {
						if (bulletData[id][j][4] == 0) {
							bulletData[id][j][4] = 1;
							bulletData[id][j][0] = Array.getInt(playerData[id],0)+12;
							bulletData[id][j][1] = Array.getInt(playerData[id],1)+12;
							bulletData[id][j][2] = 0;
							bulletData[id][j][3] = -bSpeed;
							break;
						}
					}
					break;
				case ("down"):
					for (int j = 0; j < bulletData[id].length; j++) {
						if (bulletData[id][j][4] == 0) {
							bulletData[id][j][4] = 1;
							bulletData[id][j][0] = Array.getInt(playerData[id],0)+12;
							bulletData[id][j][1] = Array.getInt(playerData[id],1)+12;
							bulletData[id][j][2] = 0;
							bulletData[id][j][3] = bSpeed;
							break;
						}
					}
					break;
				default:

				}
			}
		}
	}

}
