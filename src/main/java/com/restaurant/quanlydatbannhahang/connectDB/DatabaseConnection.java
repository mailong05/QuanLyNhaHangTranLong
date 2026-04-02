package com.restaurant.quanlydatbannhahang.connectDB;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DatabaseConnection {
    private static final String DEFAULT_URL = "jdbc:sqlserver://localhost:1433;databaseName=QuanLyDatBan;encrypt=true;trustServerCertificate=true";
    private static final String DEFAULT_USERNAME = "sa";
    private static final String DEFAULT_PASSWORD = "sapassword";

    private static final String URL;
    private static final String USERNAME;
    private static final String PASSWORD;

    private static Connection connection = null;

    static {
        Properties props = loadProperties();
        URL = resolveConfig("DB_URL", props.getProperty("db.url"), DEFAULT_URL);
        USERNAME = resolveConfig("DB_USERNAME", props.getProperty("db.username"), DEFAULT_USERNAME);
        PASSWORD = resolveConfig("DB_PASSWORD", props.getProperty("db.password"), DEFAULT_PASSWORD);
    }

    private static Properties loadProperties() {
        Properties props = new Properties();
        try (InputStream fis = new FileInputStream("db.properties")) {
            props.load(fis);
            return props;
        } catch (IOException ignored) {
            // Fall back to classpath db.properties or defaults
        }
        try (InputStream is = DatabaseConnection.class.getClassLoader().getResourceAsStream("db.properties")) {
            if (is != null) {
                props.load(is);
            }
        } catch (IOException ignored) {
            // Use default configuration
        }
        return props;
    }

    private static String resolveConfig(String envKey, String propValue, String defaultValue) {
        String envVal = System.getenv(envKey);
        if (envVal != null && !envVal.isBlank()) {
            return envVal.trim();
        }
        if (propValue != null && !propValue.isBlank()) {
            return propValue.trim();
        }
        return defaultValue;
    }

    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
                connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                return connection;
            }
            return connection;
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static boolean isConnected() {
        try {
            return connection != null && !connection.isClosed();
        } catch (SQLException e) {
            return false;
        }
    }
}
