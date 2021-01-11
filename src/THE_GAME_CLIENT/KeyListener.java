//package THE_GAME_CLIENT;
//
//import java.awt.event.KeyEvent;
//
//public class KeyListener {
//	public void keyPressed(KeyEvent e) {
//		int key = e.getKeyCode();
//		try {
//
//			if (key == KeyEvent.VK_W) {
//				toServer.put(client.getID(), "move", "up");
//			}
//
//			if (key == KeyEvent.VK_S) {
//				toServer.put(client.getID(), "move", "down");
//			}
//
//			if (key == KeyEvent.VK_A) {
//				toServer.put(client.getID(), "move", "left");
//			}
//
//			if (key == KeyEvent.VK_D) {
//				toServer.put(client.getID(), "move", "right");
//			}
//
//		} catch (InterruptedException e1) {
//			e1.printStackTrace();
//		}
//	}
//}
