package dev.syntax;

import dev.syntax.model.Bus;
import dev.syntax.model.Student;
import dev.syntax.model.Transportation;

public class Main {

  public static void main(String[] args) {
    // 학생 인스턴스 생성
	  Student student = new Student("tom", 2000);
    
    // 버스 인스턴스 생성
	  Transportation bus = new Bus(9711);
	  student.take(bus);
	  student.take(bus);

	  bus.printInfo();
	  
  }

}
