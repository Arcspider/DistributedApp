package THE_GAME;

import org.jspace.*;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.Buffer;

public class Client {
    private Space gameServer;

    public Client(Space gameServer){
        this.gameServer = gameServer;
    }

    public static void main(String[] args) throws IOException, InterruptedException {
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
        //Enter URI to server
        String uri = input.readLine();

        RemoteSpace serverConnection = new RemoteSpace(uri);

        Object[] initialConnection = serverConnection.get(new FormalField(String.class), new FormalField(String.class), new FormalField(String.class));

        String id = initialConnection[0].toString();

        while(true){
            String cmd = input.readLine();
            serverConnection.put(id,cmd,"server");
        }
    }

}
