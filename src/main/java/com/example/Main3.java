package com.example;

import com.example.config.Helper;

import java.sql.*;

public class Main3 {
    static Connection con;
    //method to create a table
    void create_table() throws SQLException {
        con= Helper.makecon();
        Statement st=con.createStatement();
        int rowsAffected=st.executeUpdate("CREATE TABLE MY(ID NUMBER PRIMARY KEY,NAME VARCHAR(22))");
        IO.println(rowsAffected+" rows affected");
        if(rowsAffected==0)
        {
            IO.println("table created");
        }
    }
    //method to insert a table
    void insert_table() throws SQLException {
        con= Helper.makecon();
        PreparedStatement ps=con.prepareStatement("insert into MY values(?,?)");
        ps.setInt(1,100);
        ps.setString(2,"rupsa");
        int rowsAffected=ps.executeUpdate();
        if(rowsAffected==1)
        {
            IO.println("1 record inserted");
        }
    }
    //method to insert a table(bulk of records insertion)
    void bulk_insert() throws SQLException {
        con = Helper.makecon();
        Statement st = con.createStatement();
        st.addBatch("insert into MY values(200,'a')");
        st.addBatch("insert into MY values(300,'b')");
        st.addBatch("insert into MY values(400,'c')");
        st.addBatch("insert into MY values(500,'d')");
        st.addBatch("insert into MY values(600,'e')");
        st.addBatch("insert into MY values(700,'f')");
       int [] u=st.executeBatch();
       for(int i=0;i<u.length;i++) {
           IO.println("update count "+u[i]);
       }
           st.clearBatch();
    st.close();
    }
    //method to update a table
    void update_table(int id,String name) throws SQLException {
        con= Helper.makecon();
        PreparedStatement ps=con.prepareStatement("update MY set NAME=? where ID=?");
        ps.setString(1,name);
        ps.setInt(2,id);
        int rowsAffected=ps.executeUpdate();
        if(rowsAffected==1)
        {
            IO.println("1 record updated");
        }
    }
    //method to delete a table
    void delete_table(int id) throws SQLException {
        con= Helper.makecon();
        PreparedStatement ps=con.prepareStatement("delete from MY where ID=?");
        ps.setInt(1,id);
        int rowsAffected=ps.executeUpdate();
        if(rowsAffected==1)
        {
            IO.println("1 record deleted");
        }
    }
    //sql can be anything
    void do_anySql(String sql) throws SQLException {
        con= Helper.makecon();
        Statement st=con.createStatement();
        boolean status=st.execute(sql);
        if(status==true)
        {
            ResultSet rs=st.getResultSet();
            while(rs.next()){
                IO.println(rs.getInt("id") + " is " + rs.getString("name"));
            }
        }
        else{
            IO.println("anything other than select");
        }
    }
    public static void main()  {
        IO.println("jdbc Test");
        Main3 m=new Main3();
        try {
            //m.create_table();
           // m.insert_table();
           // m.bulk_insert();
            //m.update_table(200,"srija");
            //m.delete_table(200);
           m.do_anySql("select * from MY");
           IO.println("-".repeat(30));
            //m.do_anySql("create table pop (id number)");
            IO.println("-".repeat(30));
            m.do_anySql("insert into pop values(2)");
            IO.println("-".repeat(30));
            m.do_anySql("delete from pop");
            IO.println("-".repeat(30));
            m.do_anySql("drop table pop purge");
        } catch (SQLException e) {
            IO.println("sqlException"+e.getMessage());
        }
    }
}
