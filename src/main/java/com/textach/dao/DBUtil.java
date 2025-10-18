package com.textach.dao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
//?useSSL=false&serverTimezone=UTC
public class DBUtil 
{
	private static final String URL = "jdbc:mysql://localhost:3306/textach4";
    private static final String USER = "root";
    private static final String PASS = "Subbu@2004";

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
