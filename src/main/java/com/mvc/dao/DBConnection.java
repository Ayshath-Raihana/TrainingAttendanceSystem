package com.mvc.dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	
	public static Connection getConnection() {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/training_attendance_db",
                "root",
                "Cheyyu@13"
            );

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}