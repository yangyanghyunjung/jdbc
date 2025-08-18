package dev.syntax.step01_overview;

public class Main2 {

	public static void main(String[] args) {
		System.setOut(new CustomPrintStream(System.out, true));
		
		// 2개의 스레드 생성
		Thread thread1 = new Thread(() -> {
			for (int i = 0; i < 10; i++) {
				System.out.println(true);
			}
		});
	
		Thread thread2 = new Thread(() -> {
			for (int i = 0; i < 10; i++) {
				System.out.println(false);
			}
		});
		
		// 스레드 실행
		thread1.start();
		thread2.start();
		
		// 1 스레스는 true 10번 출력

		// 2 스레스는 false 10번 출력
		
		
		

	}

}
