package zombie_Server;
import org.jspace.ActualField;
import org.jspace.Space;

public class PlayerTick implements Runnable {
	private Space space;
	private Space playerSpace;
	private int WIDTH = 980, HEIGHT = WIDTH / 12 * 9;
	private int[][] playerData;
	private boolean[][] playerD;

	public PlayerTick(Space space, Space playerSpace, int[][] playerData, boolean[][] playerD) {
		this.space = space;
		this.playerSpace = playerSpace;
		this.playerData = playerData;
		this.playerD = playerD;
	}

	@Override
	public void run() {
		while (true) {
			try {
				Object[] t = space.get(new ActualField("tick"), new ActualField("player"));
			} catch (InterruptedException e1) {
			}
			for (int i = 0; i < 2; i++) {
				int newX = playerData[i][0] + playerData[i][2];
				int newY = playerData[i][1] + playerData[i][3];
				if (!(newX >= WIDTH - 32) && !(newX <= -5)) {
					playerData[i][0] = newX;
				}
				if (!(newY >= HEIGHT - 56) && !(newY <= -5)) {
					playerData[i][1] = newY;
				}
				if (playerData[i][5] > 0) {
					playerData[i][5]--;
				}
				if (playerData[i][4] == 0) {
					playerData[i][6] = 0;
				}
			}
			if (playerD[0][0] || playerD[0][1] || playerD[0][2] || playerD[0][3]) {
				try {
					playerSpace.put(0, 0, "move", playerData[0][0], playerData[0][1]);
					playerSpace.put(1, 0, "move", playerData[0][0], playerData[0][1]);
				} catch (InterruptedException e) {
				}

			}
		}
	}
}
