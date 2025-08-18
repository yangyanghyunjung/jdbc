package dev.syntax.step02_practice;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import dev.syntax.step02_practice.util.DBUtil;

public class Main2 {

	
	private static Connection connection;
	private static Statement statement;
	
	public static void main(String[] args) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			connection = DBUtil.getConnection("jdbc.properties");
			
			statement = connection.createStatement();
			
			final String sql = "SELECT Now()";
			ResultSet rs = statement.executeQuery(sql);
			
			while(rs.next()) {
				String now = rs.getString(1); // 결과셋 테이블의 첫 번째 컬럼
				System.out.println("현재 시간: " + now);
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
