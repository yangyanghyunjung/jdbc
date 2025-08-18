package dev.syntax.step02_constructor;

public class Main2 {

	public static void main(String[] args) {
		// Mouse
		Mouse jerry = new Mouse();
		System.out.println(jerry);
		jerry.age = 5;
		
		Mouse mickey = new Mouse(5); // 생성자는 기본적으로 크ㅡㄹ래스가 가진 필드를 초기화할 때 사용
		System.out.println(mickey);
		System.out.println(mickey.age);
		
		
	}

}
