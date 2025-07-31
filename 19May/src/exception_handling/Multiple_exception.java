package exception_handling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Multiple_exception {

	public static void main(String[] args) {
		
		try {
			Scanner scan = new Scanner(System.in);
			int arr[] = new int[5];
			int a;
			System.out.println("Enter number for a");
			a = scan.nextInt();	
			int b;
			System.out.println("Enter number for b");
			b = scan.nextInt();
			int c = a/b;
			System.out.println("The result is"+" "+c);
			System.out.println("Enter array index");
			int index = scan.nextInt();
			arr[index]=5;
			}
		catch(InputMismatchException e) {
			System.out.println("input mismatch");
		}
		catch(ArithmeticException e) {
			System.out.println("arithmetic");
		}
		catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Array Exception");
		}
			catch(Exception e) {
				System.out.println(" ");
			}
			
			System.out.println("Program executed");
			
			System.out.println("Successfully");

	}

}
