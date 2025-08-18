package dev.syntax.step02_practice;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;
import java.util.Scanner;

import dev.syntax.step02_practice.util.DBUtil;

public class Step02WithSQLMapper {
    
    // DBMS 서버 접속 정보
    private static Connection connection;
    private static Statement statement;
    
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
          
          // 사용자 입력 받기
            System.out.print("조회할 사용자 이름을 입력하세요: ");
            String inputName = sc.nextLine();
                        
            // 1. DB 연결
            connection = DBUtil.getConnection("src/main/resources/jdbc.properties");
            System.out.println(connection);
            
            Properties prop = new Properties();
      try {
        prop.loadFromXML(new FileInputStream("src/main/resources/sql_mapper.xml"));
        
        final String selectQuery = prop.getProperty("getCustomers");
        
        // 2. Statement 객체 생성
              statement = connection.createStatement();
              
              System.out.println("실행할 쿼리: " + selectQuery);
              
              // 3. 실행
              ResultSet rs = statement.executeQuery(selectQuery);
              
              // 4. 결과 출력
              while (rs.next()) {
                  System.out.println("ID: " + rs.getInt("customer_id")
                      + ", First name: " + rs.getString("first_name")
                      + ", Last name: " + rs.getString("last_name"));
              }
        
      } catch (IOException e) {
        e.printStackTrace();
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

