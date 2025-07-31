package operators_exm;

public class Logical_operator {

	public static void main(String[] args) {
		
		int a = 50;
		int b = 30;
		
		System.out.println((b<=a)&&(a>=b));
		System.out.println((a<=b)||(b<=a));
		System.out.println(!((a>=b)&&(b<=a)));
		

	}

}
