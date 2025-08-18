package dev.step01_basic;

import java.util.logging.Level;
import java.util.logging.Logger;

public class Step01Logging {
	
	// 로깅 수행하는 Logger 객체 생성
	
	private static final Logger logger 
	= Logger.getLogger("Step01Logging");
	public static void main(String[] args) {
		// 로그를 남기기 위해서는 Logger 객체를 통해 가능
		// java.util.logging의 기본 로그레벨은 INFO
		logger.log(Level.INFO, "INFO 레벨의 로그 메세지 입니다.");
		
		logger.log(Level.WARNING, "WRINING 레벨의 로그 메세지 입니다.");

		logger.log(Level.FINE, "FINE 레벨의 로그 메세지 입니다.");
	}
}
