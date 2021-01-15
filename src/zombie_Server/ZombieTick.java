package zombie_Server;

import org.jspace.ActualField;
import org.jspace.Space;

public class ZombieTick implements Runnable {
	private Zombie[] zombieData;
	private Space space;
	private Space zombieSpace;

	public ZombieTick(Space space, Space zombieSpace, Zombie[] zombieData) {
		this.space = space;
		this.zombieSpace = zombieSpace;
		this.zombieData = zombieData;
	}

	@Override
	public void run() {
		while (true) {
			try {
				Object[] t = space.get(new ActualField("tick"), new ActualField("zombie"));
			} catch (InterruptedException e1) {
			}
			for (int i = 0; i < zombieData.length; i++) {
				if (zombieData[i] != null) {
					if (zombieData[i].getAlive()) {
						zombieData[i].move();
						if (zombieData[i].hitByBullet()) {
							try {
								space.put(0, "remove", i);
								space.put(1, "remove", i);
							} catch (InterruptedException e) {
								// TODO Auto-generated catch block
								e.printStackTrace();
							}

						}
					}
					try {
						zombieSpace.put(0, i, "moveZombie", zombieData[i].getX(), zombieData[i].getY());
						zombieSpace.put(1, i, "moveZombie", zombieData[i].getX(), zombieData[i].getY());
					} catch (InterruptedException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
			}
		}
	}
}
