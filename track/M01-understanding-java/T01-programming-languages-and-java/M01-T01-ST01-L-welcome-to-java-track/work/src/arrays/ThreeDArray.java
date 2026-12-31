package arrays;

import java.util.Scanner;

public class ThreeDArray {
	
	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		int[][][] a= new int[3][3][5];
		
		System.out.println("Enter the elements: ");
		for(int i = 0 ; i < a.length; i++) {
			for(int j =0 ; j < a[i].length; j++) {
				for(int k =0; k < a[i][j].length; k++) {
					a[i][j][k] = scan.nextInt();
				}
				System.out.println();
			}
		}
		System.out.println("The elements are");
		for(int i = 0 ; i < a.length; i++) {
			for(int j =0 ; j < a[i].length; j++) {
				for(int k =0; k < a[i][j].length; k++) {
					System.out.print(a[i][j][k]+" ");
				}
				System.out.println();
			}
		}
	}

}
