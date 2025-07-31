package functions_java;

class Calculator {
	
	void addition () {                    // Void - nothing // doesn't accept inputs / Parameters
		
		int num1, num2, sum;
		num1=30;
		num2=40;
		sum=num1+num2;
		System.out.println("The sum is"+" "+sum);
	}
}

public class NoInput_NoReturn {

	public static void main(String[] args) { // Object should be created in main method
		
		Calculator c1 = new Calculator();
		c1.addition();

	}

}
