package dev.syntax;

/*
 * 추상화, 모델링 과정을 거쳐야 함
 * - 학생 클래스
 *     - 필드
 *       - 이름, 잔액(버스비)
 *     - 메서드
 *       - 버스에 탑승하기 위한 기능(메서드)
 *       - 남은 잔액 확인 기능
 * 
 * */

public class Student {
	String name;
	int balance;
	
	
	// Alt + shift + s
	public Student(String name, int balance) {
		this.name = name;
		this.balance = balance;
	}


	public void takeBus(Bus bus) {
		bus.take(balance);
		balance -= 1000;
	}
	
	public void takeSubway(Subway subway) {
		subway.take(balance);
		balance -= 2000;
	}
	
	
	void printInfo() {
		System.out.println(balance);
	}
}
