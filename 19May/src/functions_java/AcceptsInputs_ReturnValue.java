package functions_java;

class Value{
	
	int add(int num1, int num2) {
		int sum;
		sum=num1+num2;
		return sum;
	}
}

public class AcceptsInputs_ReturnValue {

	public static void main(String[] args) {
		
		Value var = new Value();
		int res = var.add(50, 20);
		System.out.println(res);

	}

}
