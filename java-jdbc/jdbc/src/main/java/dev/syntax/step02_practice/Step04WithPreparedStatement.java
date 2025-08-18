package dev.syntax.step02_practice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Step04WithPreparedStatement {
	// DBMS 서버 접속 정보
    private static final String USER_NAME = "root";
    private static final String PASSWORD = "1234";
    private static final String DB_URL = "jdbc:mysql://localhost:3306/";
    private static final String DATABASE_SCHEMA = "sakila";
    
    private static Connection connection;
    private static PreparedStatement statement;
    
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
          
          // 사용자 입력 받기
            System.out.print("조회할 사용자 이름을 입력하세요: ");
            String inputName = sc.nextLine();
                        
            // 1. DB 연결
            connection = DriverManager.getConnection(DB_URL + DATABASE_SCHEMA, USER_NAME, PASSWORD);
            // prepareStatement() 메서드 실행

            statement = connection.prepareStatement("SELECT * FROM customer WHERE first_name = ?");
            // 쿼리에 전달할 파라미터 세팅
            statement.setString(1, inputName);
            
            
            // 4. 실행
            ResultSet rs = statement.executeQuery();
            
            // 5. 결과 출력
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("customer_id")
                    + ", First name: " + rs.getString("first_name")
                    + ", Last name: " + rs.getString("last_name"));
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (statement != null) statement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
