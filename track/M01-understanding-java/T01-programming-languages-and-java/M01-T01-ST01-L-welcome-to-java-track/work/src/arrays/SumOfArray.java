package arrays;

import java.util.Scanner;

public class SumOfArray {
	
	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		int[] a = new int[5];
		
		
		System.out.println("Enter the values");
		for(int i =0 ; i < a.length; i ++) {
			a[i] = scan.nextInt();
		}
		System.out.println("Values are: ");
		for(int i =0; i<a.length; i++) {
			System.out.println(a[i]);
		}
		
		int sum =0;
		
		for(int i =0 ; i <a.length; i++) {
			sum+= a[i];
		}
		
		System.out.println("The sum of an array is: "+sum);
		
	}

}
