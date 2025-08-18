package dev.syntax;

import java.sql.Connection;
import java.sql.SQLException;

import dev.syntax.config.HikariCPDataSourceV2;

public class Step05 {

	public static void main(String[] args) throws SQLException, InterruptedException {
		Connection connection1 =  HikariCPDataSourceV2.getConnection();
		
		Thread.sleep(10000);
		
		System.out.println("3초 후.. 반납");
		connection1.close();
		
		
		
		
		
		
	}

}
