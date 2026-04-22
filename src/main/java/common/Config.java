package common;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Config {
    private static final Properties properties = new Properties();

    static {
        try (FileInputStream in = new FileInputStream("src/main/resources/config.properties")) {
            properties.load(in);
        } catch (IOException e) {
            System.err.println("Ошибка загрузки конфига! Используем значения по умолчанию.");
        }
    }

    public static int getPort() {
        return Integer.parseInt(properties.getProperty("server.port", "8080"));
    }

}
