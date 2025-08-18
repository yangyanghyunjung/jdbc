package dev.syntax.step02_create_thread;

public class Ex01 {

	public static void main(String[] args) {
		FirstThread firstThread = new FirstThread();
		FirstThread secondThread = new FirstThread();
		
		// 스레드 싱행
		firstThread.start();
		secondThread.start();
	}

}
