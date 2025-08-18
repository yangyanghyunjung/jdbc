package dev.syntax.step01_jdbc_test;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Properties;

/**
 * JDBC 적용
 */
public class JDBC_Propertise {

	// 1. DBMS 서버에 접근하기 위한 설정 정보 작성

	public static void main(String[] args) {
		Properties props = new Properties();
		
		try (InputStream input = JDBC_Propertise.class.getClassLoader().getResourceAsStream("db.properties")) {
            if (input == null) {
                System.out.println("unable to find db.properties");
                return;
            }

            // properties 파일 로드
            props.load(input);

            String url = props.getProperty("db.url");
            String username = props.getProperty("db.username");
            String password = props.getProperty("db.password");
            String driver = props.getProperty("db.driver");

            // 드라이버 로드
            Class.forName(driver);

            try (Connection conn = DriverManager.getConnection(url, username, password);
                 Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery("SELECT customer_id, store_id, first_name FROM customer")) {

            	System.out.printf("%-12s %-9s %-20s%n", "CUSTOMER_ID", "STORE_ID", "FIRST_NAME");
            	System.out.println("------------ --------- ----------------");
                while (rs.next()) {
                	int customer_id = rs.getInt(1);
    				int store_id = rs.getInt(2);
    				String first_name  = rs.getString(3);
    				
    				System.out.printf("%-12d %-9d %-20s%n", customer_id, store_id, first_name);
    				
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
		
		
	}

}
