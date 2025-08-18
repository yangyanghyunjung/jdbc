package dev.syntax.step03_extends;

public class Mouse extends Animal{
//	int age;
//	String color;
	String address;   // Mouse만이 가지는 특성
	
	
	public Mouse(int age, String color) {
		super(age, color);
//		this.age = age;
//		this.color = color;
	}


	public Mouse(int age, String color, String address) {
		super(age, color);
		this.address = address; // 자신의 필드는 자신의 클래스에서 초기화
	}
	
	
}
