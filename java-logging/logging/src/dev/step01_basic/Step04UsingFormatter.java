package dev.step01_basic;

import java.util.logging.ConsoleHandler;
import java.util.logging.Formatter;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Step04UsingFormatter {

	private static final Logger logger = Logger.getLogger(Step04UsingFormatter.class.getName());

	public static void main(String[] args) { 
		
		Logger rootLog = Logger.getLogger("");
		rootLog.setLevel( Level.FINE ); // // 전역 설정 변경
		rootLog.getHandlers()[0].setLevel( Level.FINE ); // logger 설정 변경(전역 설정 변경과 동일하게)
		
		// 콘솔 출력을 담당하는 ConsoleHandler 인스턴스 생성 - default가 console 출력이지만, Formatter 설정을 위해 생성
		Handler consoleHandler = new ConsoleHandler();

		// 출력 방식 포매팅해주는 역할인 Formatter 객체 생성 
		Formatter logFormatter = new MyFormatter();
//		Formatter logFormatter = new AnotherFormatter(); // 다른 핸들러로 교체, 
		
		// 핸들러에 formatter 등록
		consoleHandler.setFormatter(logFormatter);
		
		// Logger에 핸들러 등록
		logger.setUseParentHandlers(false); // 기본 포매터가 동작하기 때문에 부모 핸들러 비활성화 
		logger.addHandler(consoleHandler);
		
		logger.log(Level.INFO, "INFO 레벨 출력");
		logger.log(Level.WARNING, "WARNING 레벨 출력");
		
	}

}