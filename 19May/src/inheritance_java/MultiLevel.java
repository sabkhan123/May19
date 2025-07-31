package inheritance_java;

class X{
	int a;
	void display() {
		System.out.println(a);
	}
}

class Y extends X{
	int b;
	void show() {
		System.out.println(b);
	}
}

class Z extends Y{
	int c;
	void print() {
		System.out.println(c);
	}
}

public class MultiLevel {

	public static void main(String[] args) {
		
		Z obj = new Z();
		obj.a=100;
		obj.b=200;
		obj.c=300;
		obj.display();
		obj.show();
		obj.print();

	}

}
