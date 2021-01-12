package zombie_Client;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.awt.image.ImageObserver;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;

import javax.imageio.ImageIO;

import org.jspace.ActualField;
import org.jspace.FormalField;
import org.jspace.RemoteSpace;
import org.jspace.Space;

import zombie_Client.Game.STATE;
import zombie_Server.Server;

public class Menu extends MouseAdapter {

	private Game game;
	private Client client;
	private String URI = "tcp://localhost:31146/lobby?keep";
	private Space lookForServer;
	private Graphics g;
	private int currentPlayers;

	private boolean hasClickedHostButton;
	private boolean hasClickedJoinButton;
	private boolean hasClickedReadyButton;

	public Menu(Game game, Client client) throws UnknownHostException, IOException {
		this.client = client;
		this.game = game;
		hasClickedHostButton = hasClickedJoinButton = hasClickedReadyButton = false;
		currentPlayers = 0;
	}

	public void mousePressed(MouseEvent e) {
		int mx = e.getX();
		int my = e.getY();

		if (!hasClickedHostButton) {
			if (mouseOnTarget(mx, my, 300, 150, 340, 100)) {
				new Thread(new Server()).start();

				try {
					lookForServer = new RemoteSpace(URI);
					hasClickedHostButton = true;
				} catch (IOException e1) {
				}

			}
		}

		if (mouseOnTarget(mx, my, 300, 350, 340, 100)) {
			// This should start the game and let the client join
			if (!hasClickedJoinButton) {
				hasClickedJoinButton = true;
				try {
					lookForServer = new RemoteSpace(URI);
				} catch (IOException e3) {
				}

				Object[] t;
				try {
					t = lookForServer.getp(new ActualField("ServerExists"));
					if (t != null) {

						try {

							client.joinGame();

						} catch (IOException | InterruptedException e1) {
						}
					}

				} catch (InterruptedException e2) {
				}

			}
		}
		
		if (mouseOnTarget(mx, my, 300, 500, 340, 100)) {
			System.out.println("Click");
			if (!hasClickedReadyButton) {
				hasClickedReadyButton = true;
				try {
					lookForServer.put("ReadyPressed");
					lookForServer.get(new ActualField("beginGame"));
					game.setServer();
				} catch (InterruptedException | IOException e1) {
				}
			}
		}

	}

	public void mouseReleased(MouseEvent e) {
		int mx = e.getX();
		int my = e.getY();

	}

	private boolean mouseOnTarget(int mx, int my, int x, int y, int width, int height) {
		if (mx > x && mx < x + width) {
			if (my > y && my < y + height) {
				return true;
			} else
				return false;
		} else
			return false;
	}

	public void render(Graphics g) throws InterruptedException, MalformedURLException, IOException {
		Font fnt = new Font("arial", 1, 50);
		Font fnt2 = new Font("arial", 1, 20);
		g.setFont(fnt);

		g.setColor(Color.red);
		g.drawString("Zombie Survival Menu", 205, 120);

		if (hasClickedHostButton) {
			g.setColor(Color.gray);
			updatePlayerCount();
			g.setFont(fnt2);
			g.drawString("Players joined: " + currentPlayers, 385, 300);
		} else {
			g.setColor(Color.red);
		}
		g.setFont(fnt);
		g.drawRect(300, 150, 340, 100);
		g.drawString("Host Game", 335, 215);
		
		if(hasClickedJoinButton) {
			g.setColor(Color.gray);
		} else {
			g.setColor(Color.red);			
		}
		g.drawRect(300, 350, 340, 100);
		g.drawString("Join Game", 340, 415);

		if(hasClickedReadyButton) {
			g.setColor(Color.gray);
		} else {
			g.setColor(Color.red);
		}
		g.drawRect(300, 500, 340, 100);
		g.drawString("Ready", 388, 565);

	}

	public void updatePlayerCount() throws InterruptedException {
		Object[] t = lookForServer.getp(new ActualField("#Players"), new FormalField(Integer.class));
		if (t != null) {
			int checkNumber = (int) t[1];
			if (checkNumber > currentPlayers) {
				currentPlayers = checkNumber;
			}
		}
	}

}
