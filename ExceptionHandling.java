package Day_6;

import java.util.Scanner;

public class ExceptionHandling {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Eneter a numerator: ");
		int num=sc.nextInt();
		
		System.out.println("Enter a denominator: ");
		int den=sc.nextInt();
		
		try {
			int result=num/den;
			System.out.println("result is :"+result);
			
			int arr[]=new int[4];
			arr[5]=345;
			
		}catch(Exception e) {
			System.out.println("Cannot divide num by zero");
			System.out.println("Index not valid");
		}
		finally {
			System.out.println("Finally block always be executed");
		}
	}
}
