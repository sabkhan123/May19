package exception_handling;

import java.util.Scanner;

public class Exception_exm {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		int a;
		System.out.println("Enter number for a");
		a = scan.nextInt();	
		int b;
		System.out.println("Enter number for b");
		b = scan.nextInt();
		int c = a/b;
		System.out.println("The result is"+" "+c);
		
		System.out.println("Program executed");
		
		System.out.println("Successfully");

	}

}
