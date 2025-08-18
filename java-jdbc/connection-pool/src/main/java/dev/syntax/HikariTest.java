package dev.syntax;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import java.sql.Connection;
import java.sql.SQLException;

public class HikariTest {
    public static void main(String[] args) throws InterruptedException, SQLException {
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl("jdbc:mysql://localhost:3306/testdb");
        config.setUsername("root");
        config.setPassword("1234");

        // 풀 설정
        config.setMaximumPoolSize(5);
        config.setMinimumIdle(2); // 최소 유휴 커넥션
        config.setIdleTimeout(10000); // 10초

        HikariDataSource ds = new HikariDataSource(config);

        // 1) 커넥션 3개 빌려오기
        Connection c1 = ds.getConnection();
        Connection c2 = ds.getConnection();
        Connection c3 = ds.getConnection();
        System.out.println("== 커넥션 3개 사용 중 ==");

        // 2) 2개 반환
        c2.close();
        c3.close();
        System.out.println("== 커넥션 2개 반환 ==");

        // 3) idleTimeout 테스트
        System.out.println("10초 대기...");
        Thread.sleep(12000);

        // 4) 남아있는 커넥션 개수 확인
        System.out.println("남아있는 커넥션 풀 크기: " + ds.getHikariPoolMXBean().getIdleConnections());

        // 리소스 정리
        c1.close();
        ds.close();
    }
}