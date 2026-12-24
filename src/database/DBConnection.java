
package database;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public DBConnection() {
    }

    public static Connection getConnection() {

        Connection con = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            String host = System.getenv("DB_HOST");
            String port = System.getenv("DB_PORT");
            String dbName = System.getenv("DB_NAME");

            String username = System.getenv("DB_USERNAME");
            String password = System.getenv("DB_PASSWORD");

            if (host == null) host = "localhost";
            if (port == null) port = "3306";
            if (dbName == null) dbName = "exam_seating";

            if (username == null || password == null) {
                throw new Exception("Database environment variables are missing!");
            }

            String url = "jdbc:mysql://" + host + ":" + port + "/" + dbName;

            con = DriverManager.getConnection(url, username, password);

            System.out.println("Database Connected Successfully");

        } catch (Exception e) {
            System.out.println("Database Connection Failed!");
            e.printStackTrace();
        }

        return con;
    }
}
