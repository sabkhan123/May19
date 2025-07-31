package array_java;

import java.util.Scanner;

public class One_D {

	public static void main(String[] args) {
		
		int arr[] = new int[5];
		Scanner scan = new Scanner (System.in); // for inputs which user want to store in memory insted of hard coding
		
//		Loop for collecting inputs
		
//		for (int i=0; i<5; i++) {
			for (int i=0; i<arr.length; i++) {
			System.out.println("Enter the number");
			arr[i] = scan.nextInt(); // collects the value of i and stores in array[i]
		}
		
//		Loop for printing the values
		
//		for (int i=0; i<5; i++) {
		for (int i=0; i<arr.length; i++) {
			System.out.println(arr[i]);
		}
		
		
	}

}
