package abstract_class;

import java.util.Scanner;

public class Circle extends Shape{

	float radius;
	@Override
	void CollectInput() {
		Scanner scan= new Scanner(System.in);
		System.out.println("Enter the radius");
		radius=scan.nextFloat();
	}
	@Override 
		void CalculateArea(){
		area = 3.14f*radius*radius;
	}
}
