package com.Db_connection;

import java.sql.SQLException;

public class main {
    public static void main(String[] args) throws SQLException {
        Dbconnection db=new Dbconnection();
        db.getDBConnection();
    }
}
