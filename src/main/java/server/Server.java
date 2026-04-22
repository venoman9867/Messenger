package server;

import common.Config;
import java.io.*;
import java.net.*;
import java.util.*;

public class Server {
    private static final Set<PrintWriter> clientWriters = Collections.synchronizedSet(new HashSet<>());

    private static final Map<String, String> USERS = Map.of(
            "admin", "1234",
            "ivan", "qwerty",
            "user", "pass"
    );

    static void main() {
        try (ServerSocket serverSocket = new ServerSocket(Config.getPort())) {
            System.out.println("Сервер запущен на порту " + Config.getPort());

            while (true) {
                Socket clientSocket = serverSocket.accept();
                new Thread(() -> handleClient(clientSocket)).start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void handleClient(Socket socket) {
        PrintWriter out = null;
        try {
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);

            String authData = in.readLine();
            if (authData == null || !authData.contains(":")) return;

            String[] parts = authData.split(":");
            String login = parts[0];
            String password = parts[1];

            if (USERS.containsKey(login) && USERS.get(login).equals(password)) {
                System.out.println(login + " успешно вошел.");

                out.println("AUTH_OK");

                clientWriters.add(out);
                broadcast("СИСТЕМА: " + login + " зашел в чат.");
            } else {
                out.println("AUTH_FAILED");
                return;
            }

            String message;
            while ((message = in.readLine()) != null) {
                broadcast(login + ": " + message);
            }

        } catch (IOException e) {
            System.out.println("Соединение с клиентом потеряно.");
        } finally {
            if (out != null) {
                clientWriters.remove(out);
            }
            try { socket.close(); } catch (IOException e) { e.printStackTrace(); }
        }
    }

    private static void broadcast(String message) {
        synchronized (clientWriters) {
            for (PrintWriter writer : clientWriters) {
                writer.println(message);
            }
        }
    }
}
