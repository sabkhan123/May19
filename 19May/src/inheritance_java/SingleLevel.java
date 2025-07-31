package inheritance_java;

class A{								// Parent Class
	int a=10;
	void display() {
		System.out.println(a);
	}
}

class B extends A{
	int b=20;
	void show() {
		System.out.println(b);
	}
}

public class SingleLevel {

	public static void main(String[] args) {
		
		B obj = new B();
		System.out.println(obj.a);
		System.out.println(obj.b);
		obj.display();
		obj.show();

	}

}
