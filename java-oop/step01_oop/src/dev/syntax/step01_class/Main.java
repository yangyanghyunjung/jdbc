package dev.syntax.step01_class;

// 객체지향 맥락에서의 클래스가 아닌 프로그램을 실행하기 위한 파일
public class Main {
	// 프로그램 실행은 JVM이 Main 호출하면서 시작
	
	// main
	public static void main(String[] args) {
		Mouse jerry = new Mouse();
		
		System.out.println("age : " + jerry.age);
		System.out.println("name: " + jerry.name);
		
	}
}
