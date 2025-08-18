package dev.syntax.step05_overloading;

public class Square extends Shape{
	int side;
	
	public Square(int side) {
		super();
		this.side = side;
	}

	public int calculateArea() {
		return side * side;
	}
}
