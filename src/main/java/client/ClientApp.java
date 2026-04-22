package client;

import javax.swing.*;

public class ClientApp {
    static void main() {
        SwingUtilities.invokeLater(() -> {
            LoginWindow loginWin = new LoginWindow();

            loginWin.addWindowListener(new java.awt.event.WindowAdapter() {
                @Override
                public void windowClosed(java.awt.event.WindowEvent e) {
                    if (loginWin.isAuthorized()) {
                        attemptLogin(loginWin.getLogin(), loginWin.getPassword());
                    }
                }
            });
            loginWin.setVisible(true);
        });
    }

    private static void attemptLogin(String login, String password) {
        ChatWindow chatWin = new ChatWindow();
        ClientBackend backend = new ClientBackend(chatWin::appendMessage);
        chatWin.setBackend(backend);

        if (backend.login(login, password)) {
            chatWin.setVisible(true);
            chatWin.setTitle("Telegram - " + login);
        } else {
            JOptionPane.showMessageDialog(null,
                    "Неверный логин или пароль!",
                    "Ошибка",
                    JOptionPane.ERROR_MESSAGE);
            System.exit(0);
        }
    }
}
