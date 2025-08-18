package dev.syntax.step04_encapsulation;

public class Main {

	public static void main(String[] args) {
		User user = new User("꿀벌", "1234");
		
		System.out.println(user.getUserName());
		
//		user.password;
		user.changePassword("1234", "1212");
		user.changePassword("123", "1212");
		
		user.login("꿀벌", "1234");
		user.login("꿀벌", "1212");
			
		
	}

}
