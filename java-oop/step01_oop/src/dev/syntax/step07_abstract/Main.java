package dev.syntax.step07_abstract;

public class Main {

	public static void main(String[] args) {
//		Animal a = new Animal();
//		a.sing();
		
		Dog d = new Dog();
//		d.sing();
		
		Cat c = new Cat();
//		c.sing();
		
		
		Animal[] animals = { d , c };
		
		for (Animal animal : animals) {
			animal.sing();
		}
	}

}
