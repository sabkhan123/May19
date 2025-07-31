package abstract_class;

import java.util.Scanner;

public class Square extends Shape {

	float length;
	@Override
	void CollectInput() {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the length of the square");
		length = scan.nextFloat();
	}
	@Override
	void CalculateArea() {
		area = length*length;
	}
	
}
