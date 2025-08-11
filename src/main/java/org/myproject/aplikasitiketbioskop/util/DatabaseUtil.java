package org.myproject.aplikasitiketbioskop.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseUtil {
    private static final String DB_URL = "jdbc:sqlite:D:\\Sachio\\Development\\Project\\aplikasi-tiket-bioskop\\bioskop.db";
    private static Connection connection;

    private static volatile DatabaseUtil instance = null;

    private DatabaseUtil() {
        // Private constructor to prevent instantiation
    }

    public static DatabaseUtil getInstance() {
        if (instance == null) {
            synchronized (DatabaseUtil.class) {
                if (instance == null) {
                    instance = new DatabaseUtil();
                    instance.getConnection();
                    instance.createTable();
                }
            }
        }
        return instance;
    }

    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                // Memastikan koneksi selalu aktif
                connection = DriverManager.getConnection(DB_URL);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return connection;
    }

    public static void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
                // Handle database connection closure error
            }
        }
    }

    public void createTable() {
        // Pastikan tabel user sudah ada
        String userTableSql =
                "CREATE TABLE IF NOT EXISTS user (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "name TEXT NOT NULL," +
                        "email TEXT UNIQUE NOT NULL," +
                        "password TEXT NOT NULL," +
                        "phone_number TEXT," +
                        "role TEXT CHECK (role IN ('user', 'admin')) DEFAULT 'user'," +
                        "created_at TEXT DEFAULT (datetime('now'))" +
                        ")";
        try (Statement stmt = connection.createStatement()) {
            stmt.execute(userTableSql);
        } catch (SQLException e) {
            e.printStackTrace();
            // Handle table creation error
        }
    }
}