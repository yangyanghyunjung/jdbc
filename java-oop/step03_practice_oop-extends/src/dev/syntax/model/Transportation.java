package dev.syntax.model;


/*
 * 버스, 지하철 추상화한 클래스
 * */
public abstract class Transportation {
	int transportNum;
	 int passengersCount;
	 int sales;
	 
	 
	 public Transportation(int transportNum) {
		this.transportNum = transportNum;
	}

	public abstract void take(int fee);
	  
	  public abstract void printInfo();
	
	
}
