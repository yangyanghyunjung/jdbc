package dev.syntax;

import java.sql.Connection;
import java.sql.SQLException;

import dev.syntax.config.HikariCPDataSource;

/**
 * Hikari CP 라이브러리를 적용하여 커넥션 풀 생성 및 커넥션 객체 활용
 */
public class Step03UsingHikariPool {

	public static void main(String[] args) throws SQLException {
		// Hikari 버전은 5.0.1 활용
		
		Connection connection = HikariCPDataSource.getConnection();
		System.out.println(connection);
		
//		while(true);
		// 로깅 라이브러리 - Logback
	}

}
