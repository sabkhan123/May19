package exception_handling;

import java.util.Scanner;

public class Try_Catch {

	public static void main(String[] args) {
		try {
		
		Scanner scan = new Scanner(System.in);
		int a;
		System.out.println("Enter number for a");
		a = scan.nextInt();	
		int b;
		System.out.println("Enter number for b");
		b = scan.nextInt();
		int c = a/b;
		System.out.println("The result is"+" "+c);
		}
		catch(Exception e) {
			System.out.println(" ");
		}
		
		System.out.println("Program executed");
		
		System.out.println("Successfully");

	}

}
