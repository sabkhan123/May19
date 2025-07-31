package array_java;

import java.util.Scanner;

public class Two_D {

	public static void main(String[] args) {
		
		int arr[][]= new int[2][2];
		Scanner scan = new Scanner (System.in);
		
		// For handling rows
		//for(int i=0; i<2; i++) {
			for(int i=0; i<arr.length; i++) {
			
			// For handling columns
			//for(int j=0; j<2; j++) {
			for(int j=0; j<arr[i].length; j++) {
				System.out.println("Enter the number");
				arr[i][j]= scan.nextInt();
			}
		}
		
		// Reading the contents
		
//		//for (int i=0; i<2; i++) {
//			for (int i=0; i<arr.length; i++) {
//			//for (int j=0; j<2; j++) {
//				for (int j=0; j<arr[i].length; j++) {
//				System.out.println(arr[i][j]);
//			}
//		}
			
			for(int[] num:arr) {
				for(int value:num) {
					System.out.println(value+" ");
				}
			}

	}

}
