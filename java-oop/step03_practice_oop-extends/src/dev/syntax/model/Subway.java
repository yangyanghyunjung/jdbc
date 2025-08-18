package dev.syntax.model;

public class Subway {
	int subwayNum;
	int passengersCount;
	int sales;
	
	
	public Subway(int subwayNum) {
		this.subwayNum = subwayNum;
	}

	void take(int fee) {
		passengersCount++;
		sales += fee;
	}
	
	int getCountPessenger() {
		
		return passengersCount;
	}
	
	void printInfo() {
		System.out.println(passengersCount);
	}
}
