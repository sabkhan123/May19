package functions_java;

class Adder{
	
	void add() {
		int a, b, sum;
		a=20;
		b=30;
		sum=a+b;
		System.out.println(sum);
	}
	
	void add(int a, int b) {
		int res;
		res=a+b;
		System.out.println("The result is"+" "+res);
	}
	
	void add(float x, int y) {
		float result;
		result=x+y;
		System.out.println(result);
	}
	
	void add(double c, double d) {
		double value;
		value=c+d;
		System.out.println(value);
	}
}

public class Methods_Overloading {

	public static void main(String[] args) {
		
		Adder ad = new Adder();
		ad.add();
		ad.add(22, 50);
		ad.add(20.45f, 52);
		ad.add(785, 456);
	}

}
