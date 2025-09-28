package com.example;

import com.example.config.Helper;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.SQLException;


public class Main {
    static Connection con;
    //method to print db properties or metadata of the db
    void talk_DB() throws SQLException {
        con=Helper.makecon();
        IO.println("got a connection"+con);
        DatabaseMetaData dbmd = con.getMetaData();
        IO.println("db name is:"+dbmd.getDatabaseProductName());
        IO.println("database version is:"+dbmd.getDatabaseProductVersion());
        IO.println("does it support?:"+dbmd.supportsTransactions());
        IO.println("username is:"+dbmd.getUserName());
    }

   public static void main()  {
        IO.println("jdbc Test");
        Main m=new Main();
        try {
            m.talk_DB();
        } catch (SQLException e) {
            IO.println("sqlException"+e.getMessage());
        }
    }
}
