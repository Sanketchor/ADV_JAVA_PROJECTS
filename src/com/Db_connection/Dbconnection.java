package com.Db_connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Dbconnection {

    String url="jdbc:oracle:thin:@localhost:1521:XE";
    String user="system";
    String password="sanket22";
    public  Connection getDBConnection()
        throws SQLException {

        Connection con = DriverManager.getConnection(url,user,password);
        System.out.println("database connection successfull");
            return con;



        }
    }

