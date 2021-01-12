package zombie_game;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.UnknownHostException;

import zombie_Client.Client;
import zombie_Server.Server;

public class ZombieGame {

	public static void main(String[] args) throws UnknownHostException, IOException, InterruptedException {
		Client client = new Client();
		client.createMenu();
	}
}

