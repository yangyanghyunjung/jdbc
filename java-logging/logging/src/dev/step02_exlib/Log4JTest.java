package dev.step02_exlib;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

/**
 * java.util.logging 이 아닌 
 * Apache 에서 제공하는 log4j 라이브러리를 설치 (log4.j)
 */
public class Log4JTest {
	
	private static Logger logger = LogManager.getLogger(Log4JTest.class);
	public static void main(String[] args) {
		logger.info("INFO 레벨 메세지");
		
		logger.debug("DEBUG 레벨 메세지");
		
		try {
			System.out.println(1/0);
		} catch (Exception e) {
			logger.error("Error", e);
		}
		
	}
}
