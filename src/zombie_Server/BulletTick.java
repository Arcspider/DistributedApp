package zombie_Server;

import org.jspace.ActualField;
import org.jspace.Space;

public class BulletTick implements Runnable {
	private int[][][] bulletData;
	private Space space;
	private Space bulletSpace;

	public BulletTick(Space space, Space bulletSpace, int[][][] bulletData) {
		this.space = space;
		this.bulletSpace = bulletSpace;
		this.bulletData = bulletData;
	}

	@Override
	public void run() {
		while (true) {
			try {
				Object[] t = space.get(new ActualField("tick"), new ActualField("bullet"));
			} catch (InterruptedException e1) {
			}
			
			for (int i = 0; i < bulletData.length; i++) {
				for (int j = 0; j < bulletData[i].length; j++) {
					if (bulletData[i][j][4] == 1) {
						if (bulletData[i][j][0] < -20 || bulletData[i][j][0] > 980 || bulletData[i][j][1] < -20
								|| bulletData[i][j][1] > 980 / 12 * 9) {
							bulletData[i][j][4] = 0;
						}
						bulletData[i][j][0] = bulletData[i][j][0] + bulletData[i][j][2];
						bulletData[i][j][1] = bulletData[i][j][1] + bulletData[i][j][3];
						try {
							bulletSpace.put(0, i, j, "moveBullet", bulletData[i][j][0], bulletData[i][j][1],
									bulletData[i][j][4]);
							bulletSpace.put(1, i, j, "moveBullet", bulletData[i][j][0], bulletData[i][j][1],
									bulletData[i][j][4]);
						} catch (InterruptedException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
					}
				}
			}
		}
	}
}
