package dev.syntax.example;

/**
 * 단 하나의 추상 메서드만 선언된 인터페이스를 함수형 인터페이스
 * 
 * 제약조건
 * 일반적인 인터페이스와는 다르게 함수형 인터페이스는 하나의 추상 메서드만 선언해야 함
 * 
 * 개발자가 이런 제약을 준수하였는지 자바 컴파일러를 통해 확인하기 위해서는
 * 해당 인터페이스 위에 @FunctionalInterface를 추가해주어야 함 
 */

@FunctionalInterface
public interface Calculator {
  
  int add(int a, int b);
  
  // int sub(int a, int b);
}
