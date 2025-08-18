package dev.syntax;


/*
 * 버스, 지하철 추상화한 클래스
 * */
public class Transportation {
	int transportNum;
	 int passengersCount;
	 int sales;
	 
	 public void take(int fee) {
	    sales += fee;
	    passengersCount++;
	  }
	  
	  public void printInfo() {
	    System.out.println("운송수단 " + transportNum + "번의 승객은 " + passengersCount +"명이고, 수입은 " + sales + "입니다.");
	  }
	
	
	
	
}
