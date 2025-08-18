package dev.step03_slf4j;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Logger 객체를 생성할 때 특정 구현체의 타입으로 생성하지 않음
 * 
 */

public class SLF4JTest {

	private static Logger log = LoggerFactory.getLogger("SLF4Test"); 
	public static void main(String[] args) {
		log.info("INFO 메세지");
	}

}
