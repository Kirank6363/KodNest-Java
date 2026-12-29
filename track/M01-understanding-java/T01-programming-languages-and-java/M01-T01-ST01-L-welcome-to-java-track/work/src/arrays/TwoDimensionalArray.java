package arrays;

import java.util.Scanner;

public class TwoDimensionalArray {
	
	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		int[][] a = new int[3][5];
		System.out.println("Enter the elements: ");
		for(int i =0; i < a.length; i++) {
			for(int j =0 ; j < a[i].length; j++) {
				a[i][j] = scan.nextInt();
				
			}
		}
		
		System.out.println();
		System.out.println("The elements are:");
		for(int i =0; i < a.length; i++) {
			for(int j =0 ; j < a[i].length; j++) {
				System.out.print(a[i][j]+" ");
				
			}
			System.out.println();
		}
		
		scan.close();
	}
	

}
