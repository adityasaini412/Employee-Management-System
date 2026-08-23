package employee.management.system;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.*;
import java.util.Properties;

public class Conn {

    Connection c;
    Statement s;

    public Conn() {
        try {
            Properties properties = new Properties();

            FileInputStream fis = new FileInputStream("config.properties");
            properties.load(fis);
            fis.close();

            String url = properties.getProperty("db.url");
            String username = properties.getProperty("db.username");
            String password = properties.getProperty("db.password");

            Class.forName("com.mysql.cj.jdbc.Driver");

            c = DriverManager.getConnection(url, username, password);
            s = c.createStatement();

            System.out.println("Database Connected Successfully!");

        } catch (IOException e) {
            System.out.println("config.properties file not found!");
            e.printStackTrace();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Conn();
    }
}