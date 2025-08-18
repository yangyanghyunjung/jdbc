package dev.step01_basic;

import java.util.logging.Level;
import java.util.logging.Logger;

public class Step05UsingFilter {

private static final Logger logger = Logger.getLogger(Step05UsingFilter.class.getName());
	
	public static void main(String[] args) {
		
		logger.setFilter(logRecord -> logRecord.getLevel().getName().equals("INFO") && logRecord.getMessage().contains("출력"));
		
		logger.log(Level.INFO, "INFO 레벨 출력");
		logger.log(Level.INFO, "INFO 레벨 프린트");
		logger.log(Level.WARNING, "WARNING 레벨 출력");
	}

}