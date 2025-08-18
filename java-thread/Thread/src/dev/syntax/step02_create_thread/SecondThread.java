package dev.syntax.step02_create_thread;

// 1. Runnable 인터페이스를 구현하여 스레드 생성
public class SecondThread implements Runnable {
  // Alt + Shift + s

  // 2. run() 메서드 오버라이딩
  @Override
  public void run() {
    // 3. 스레드에서 수행할 작업 내용 작성
    System.out.println("스레드 작업 시작");
    System.out.println("생성된 스레드 ID: " + Thread.currentThread().getId());
  }
  
}
