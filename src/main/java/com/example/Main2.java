package com.example;

import com.example.config.Helper;

import java.sql.*;


public class Main2 {
    static Connection con;
    //method to print db properties or metadata of the db
    void talk_DB() throws SQLException {
        con=Helper.makecon();
        Statement st=con.createStatement();
        ResultSet rs=st.executeQuery("select ename,sal,job from emp");
        while(rs.next()){
            IO.println(rs.getString("ename") + " earns " + rs.getString("sal")
                    +" works in "+rs.getString("job"));
        }
    }

    void talk_DB_deptNo(int deptno,String job) throws SQLException {
        con=Helper.makecon();
        //precompiled sql
       PreparedStatement ps=con.prepareStatement("select ename,sal,job from emp where deptno=? and job=?");
       ps.setInt(1, deptno);
       ps.setString(2, job);
       ResultSet rs=ps.executeQuery();
       while(rs.next()){
            IO.println(rs.getString("ename") + " earns " + rs.getString("sal")
                    +" works in "+rs.getString("job"));
        }
    }
    //describe the name and data type of all columns in a table
    void describe() throws SQLException {
        con=Helper.makecon();
        Statement st=con.createStatement();
        ResultSet rs=st.executeQuery("select * from emp");
        ResultSetMetaData rsmd=rs.getMetaData();
        IO.println("total columns: "+rsmd.getColumnCount());
        IO.println("first columns: "+rsmd.getColumnName(1)+" column type is: "+rsmd.getColumnTypeName(1));
        for(int i=1;i<=rsmd.getColumnCount();i++){
            IO.println("column name "+rsmd.getColumnName(i)+" type "+rsmd.getColumnTypeName(i));
        }
    }

    public static void main()  {
        IO.println("jdbc Test");
        Main2 m=new Main2();
        try {
            //m.talk_DB();
//            int d=Integer.parseInt(IO.readln("Enter deptno:"));
//            String j=IO.readln("Enter job:");
//            m.talk_DB_deptNo(d,j);
            m.describe();
        } catch (SQLException e) {
            IO.println("sqlException"+e.getMessage());
        }
    }
}

