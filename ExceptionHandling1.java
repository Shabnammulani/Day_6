package Day_6;

import java.util.Scanner;

public class ExceptionHandling1 {

	public static void main(String[] args) {
		try {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the numerator: ");
		int num=sc.nextInt();
		
		System.out.println("Enter the denominator: ");
		int den=sc.nextInt();
		
		int result=num%den;
		}catch(ArithmeticException e){
			System.out.println("Can't divide numerator with zero");
			System.out.println("Object: "+e);
			e.printStackTrace();
			System.out.println(e.getMessage());
		}finally {
			System.out.println("Finally block will always be executed no matter exception occurs or not");
		}
	}
}
