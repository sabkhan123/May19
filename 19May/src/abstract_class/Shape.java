package abstract_class;

public abstract class Shape {
	
	float area;
	abstract void CollectInput();
	abstract void CalculateArea();


void display() {
	System.out.println("The area is"+" "+area);

}
}
