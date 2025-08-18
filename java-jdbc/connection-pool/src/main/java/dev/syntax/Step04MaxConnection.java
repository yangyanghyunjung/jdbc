package dev.syntax;

import java.sql.SQLException;

import dev.syntax.config.HikariCPDataSource;
import dev.syntax.config.HikariCPDataSourceV2;

/**
 * MaxConnection?
 * - 히카리가 생성한 커넥션 개수를 초과하여 커넥션을 요청하면?
 * - 로그를 통해 어떻게 동작하는지 확인
 * 
 * -> ConnectionTimeout 옵션 테스트 시나리오
 * 
 * 커넥션 풀에 생성된 커넥션들이 모두 사용중일 경우(active),
 * 새로운 커넥션 할당 요청이 들어왔을 깨 connectionTimeout(최대 대기할 수 있는 시간)을 초과하면?
 */
public class Step04MaxConnection {

	public static void main(String[] args) throws SQLException {
		
		// 10개의 커넥션 객체를 커넥션 풀에서 추출(Active)
		for (int i = 1; i <= 10; i++) {
			HikariCPDataSourceV2.getConnection();
		}
		HikariCPDataSourceV2.getConnection(); // 11번째 객체 생성
		
		while(true);
		
		//Exception in thread "main" java.sql.SQLTransientConnectionException: HikariPool-1 - Connection is not available, request timed out after 30015ms.
		
	}

}
