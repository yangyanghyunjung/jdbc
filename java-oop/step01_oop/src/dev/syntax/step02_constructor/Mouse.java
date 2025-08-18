package dev.syntax.step02_constructor;

public class Mouse {
	int age;
	String name;
	
	
	Mouse() {
		System.out.println("마우스 호출됨");
	}
	
	Mouse(int age) {
		System.out.println(this);
		this.age = age;
	}
}
