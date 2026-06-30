package com.hostel.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {

	public static Connection getDBConnection() {

	    try {

	        Class.forName("oracle.jdbc.OracleDriver");

	        String url="jdbc:oracle:thin:@172.16.100.14:1521:orcll";

	        String user="i717824215";

	        String pass="i717824215";

	        Connection con=DriverManager.getConnection(url,user,pass);

	        con.setAutoCommit(false);

	        return con;

	    } catch(Exception e) {

	        e.printStackTrace();

	        return null;

	    }

	}
}