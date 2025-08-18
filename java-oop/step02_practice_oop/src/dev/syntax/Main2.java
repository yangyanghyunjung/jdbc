package dev.syntax;

public class Main2 {

	public static void main(String[] args) {
		Subway number2 = new Subway(2);
		
		Student student = new Student("학생", 5000);
		
		student.takeSubway(number2);
		
		student.printInfo();
		number2.printInfo();

	}

}
