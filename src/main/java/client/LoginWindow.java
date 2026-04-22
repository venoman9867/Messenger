package client;

import com.formdev.flatlaf.FlatDarkLaf;
import javax.swing.*;
import java.awt.*;

public class LoginWindow extends JFrame {
    private JTextField loginField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private boolean authorized = false;

    public LoginWindow() {
        try { UIManager.setLookAndFeel(new FlatDarkLaf()); } catch (Exception e) {}

        setTitle("Вход в Telegram");
        setSize(300, 200);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 1, 10, 10));

        loginField = new JTextField();
        loginField.putClientProperty("JTextField.placeholderText", "Логин");

        passwordField = new JPasswordField();
        passwordField.putClientProperty("JTextField.placeholderText", "Пароль");

        loginButton = new JButton("Войти");

        loginButton.addActionListener(e -> {
            if (!getLogin().isEmpty() && !getPassword().isEmpty()) {
                authorized = true;
                dispose();
            }
        });

        add(loginField);
        add(passwordField);
        add(loginButton);
    }

    public String getLogin() { return loginField.getText().trim(); }
    public String getPassword() { return new String(passwordField.getPassword()); }
    public boolean isAuthorized() { return authorized; }
}

