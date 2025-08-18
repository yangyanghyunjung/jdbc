package dev.syntax.step03_thread_lifecycle;

public class Ex01New {

	public static void main(String[] args) {
		// 스레드 객체 생성
		Thread thread = new Thread(() -> {
			System.out.println("생성된 스레드 ID" + Thread.currentThread().getId());
		});
		
		System.out.println(thread.getState());
		
		thread.start();
		System.out.println(thread.getState());
	}

}
