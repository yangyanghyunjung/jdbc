package dev.syntax.step01_overview;

public class Main {

	public static void main(String[] args) {
		System.setOut(new CustomPrintStream(System.out, true));
		System.out.println(true);
		System.out.println(Runtime.getRuntime().availableProcessors());  
		
		// 출력문 코드를 커스텀
		
		
		// CustomPrintStream이라는 클래스 생성
		
		
		// 내가 생성한 커스텀 클래스를 통해 출력문을 찍어보자
	}

}
