package dev.syntax.step07_abstract;

public class Cat extends Animal {

	// void sing()을 상속 받은 상태
	@Override
	void sing() {
//		super.sing();
		System.out.println("먀옹");
	}
	
}
