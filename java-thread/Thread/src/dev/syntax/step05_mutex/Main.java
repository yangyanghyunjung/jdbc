package dev.syntax.step05_mutex;


/**
 * Java에서 제공하는 synchronized를 직접 구현해보는 예시
 */
public class Main {

	public static void main(String[] args) throws InterruptedException {
		SharedData sharedData = new SharedData(new Mutex());
		
		Thread t1 = new Thread(sharedData::sum);
		Thread t2 = new Thread(sharedData::sum);
		
		t1.start();
		t2.start();
		
		t1.join();
		t2.join();
		
		System.out.println("최종 합계: " + sharedData.getSum());
	}

}
