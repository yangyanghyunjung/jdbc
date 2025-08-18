package dev.syntax;


/*
 * - 버스 번호(버스가 여러 대일 수 있기 때문에)
 *       - 버스의 승객 수
 *       - 버스 수익금
 *     - 메서드
 *       - 승객 탑승시키기
 *       - 승객 수 확인
 * */
public class Bus {
	int busNum;
	int passengersCount;
	int sales;
	
	
	public Bus(int busNum) {
		this.busNum = busNum;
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
