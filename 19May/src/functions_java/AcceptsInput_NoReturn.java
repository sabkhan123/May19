package functions_java;

class Application {
	void add (int a, int b) {
		int res;
		res = a+b;
		System.out.println("The sum is"+" "+res);
	}
}

public class AcceptsInput_NoReturn {

	public static void main(String[] args) {
		
		Application obj = new Application();
		
		obj.add(40, 60);
		
	}

}
