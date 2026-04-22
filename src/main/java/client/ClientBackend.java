package client;

import common.Config;
import java.io.*;
import java.net.Socket;
import java.util.function.Consumer;

public class ClientBackend {
    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;
    private Consumer<String> onMessageReceived;

    public ClientBackend(Consumer<String> onMessageReceived) {
        this.onMessageReceived = onMessageReceived;
    }

    public boolean login(String login, String password) {
        try {
            socket = new Socket("localhost", Config.getPort());
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);

            out.println(login + ":" + password);

            String response = in.readLine();
            if ("AUTH_OK".equals(response)) {
                new Thread(this::listenServer).start();
                return true;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }

    private void listenServer() {
        try {
            String str;
            while ((str = in.readLine()) != null) {
                onMessageReceived.accept(str);
            }
        } catch (IOException e) {
            onMessageReceived.accept("Соединение потеряно.");
        }
    }

    public void sendMessage(String msg) {
        if (out != null) out.println(msg);
    }
}
