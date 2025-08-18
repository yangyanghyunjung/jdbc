package dev.syntax.step02_practice;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Main {
	private static final String USER_NAME = "root";
	private static final String PASSWORD = "1234";
	private static final String DB_URL = "jdbc:mysql://localhost:3306/";
	private static final String DATABASE_SCHEMA = "sakila";
	
	private static Connection connection;
	private static Statement statement;
	
	public static void main(String[] args) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			connection = DriverManager.getConnection(DB_URL + DATABASE_SCHEMA, USER_NAME, PASSWORD);
			
			statement = connection.createStatement();
			
			final String sql = "SELECT customer_id, store_id, first_name FROM customer";
			ResultSet rs = statement.executeQuery(sql);
			
			while(rs.next()) {
				int customer_id = rs.getInt(1);
				int store_id = rs.getInt(2);
				String first_name  = rs.getString(3);
				
				System.out.println(customer_id + store_id + first_name);
			}
			
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		} finally {
			try {
				statement.close();
				connection.close();
			}catch (SQLException e) {
				e.printStackTrace();
			}
		}
		
	}

}
