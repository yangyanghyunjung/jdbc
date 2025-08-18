package dev.syntax.step02_create_thread;

public class Ex02 {

	// Runnable 구현
	public static void main(String[] args) {
		SecondThread secondThread = new SecondThread();
		Thread thread = new Thread(secondThread);
		thread.start();
	}

}
