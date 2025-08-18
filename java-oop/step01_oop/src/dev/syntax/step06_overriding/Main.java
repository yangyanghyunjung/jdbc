package dev.syntax.step06_overriding;

public class Main {
	public static void main(String[] args) {
		User user = new User("냥", "1234");
		
		user.printage();
		user.printEmail();
		
		System.out.println(user);
	}
}
