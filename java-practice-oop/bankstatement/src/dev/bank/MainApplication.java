package dev.bank;

public class MainApplication {

	public static void main(String[] args) {
		// 입출금 분석기 실행
		String filename = args[0]; // ex. args = "bank-data.csv"
		BankStatementAnalyzerWithJar.analyze(filename); // static 키워드
	}

}

/*
 * 전사적으로 내부적으로 수많은 확장자와 데이터 필드를 가진 데이터 파일을 파싱해야하는 요구사항이 있음

개발팀장이 전사적으로 공통적으로 사용할 Parser라는 인터페이스를 정의(규격)
-> 메서드 명이나 명세를 일관되게 규격화시키려고 함

AbstractParser를 통해 모든 파서 클래스들이 공통적으로 처리가 필요한 로직을 추상 클래스로 작성

JSONParser, HTMLParser 등등과 같이 개별 구체적인 파서 클래스들은 다양하게 생길 수 있음
-> AbstractParser를 상속받아서 구현하면 됨

Parser 인터페이스
- 모든 파서 클래스는 이 인터페이스를 반드시 구현해야 함
- parse(String filePath) throws ParserException 추상 메서드를 제공

AbstractParser 추상 클래스
- Parser 인터페이스를 구현한 클래스, 모든 파서들의 공통 기능을 포함함
- 공통 기능이란 validateFileExtension(String fileExtension)라고 해서 확장자가 유효한지 검증하는 메서드
-> CSVParser를 생성했다고 가정하면, .csv 파일 데이터에 대한 파싱 작업을 수행하기 전에 filePath가 .csv가 맞는지 검증

ParserException 클래스
- 파싱 과정에서 발생할 수 있는 예외(ex. 확장자 불일치)를 처리하기 위한 커스텀 예외 클래스

-----------------------------------------------------------------------------
각 하위 부서에서는 자신들의 부서에서 사용하는 데이터 타입이나 확장자에 맞게 AbstractParser 클래스를 상속받아서 구현하면 됨
ex. CSVParser, JSONParser 등등

-> CSV, JSON과 같이 개별 확장자에 대한 구체적인 파싱 로직은 구현했다고 가정하고 출력문으로 "파싱 처리 수행"..과 같이 작성 하고 끝

실행하기 위한 테스트 코드 작성
ex.
1. CSVParser 클래스를 구현했는데, 만약 다른 확장자의 파일을 전달했을 경우 예외가 발생하는지,
2. 제대로된 확장자를 넣고 파싱을 수행하면 파싱이 잘 되는지
 * */
