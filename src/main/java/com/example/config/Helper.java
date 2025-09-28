package com.example.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Helper {
//    static {
//        try {
//            Class.forName("oracle.jdbc.OracleDriver");
//        }
//        catch (ClassNotFoundException e) {
//            IO.println("jdbc Driver not found"+e.getMessage());
//        }
//
//    }
    public static Connection makecon() throws SQLException {
        return DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE","c##scott","tiger");
    }
}
