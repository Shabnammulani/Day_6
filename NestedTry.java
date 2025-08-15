package Day_6;

public class NestedTry {

	public static void main(String[] args) {
		
		int[]numbers= {100,20};
		try {
			System.out.println("Outer try block");
			
			try {
				System.out.println("Inner try block");
				int res=numbers[0]=numbers[1];
				System.out.println("Result: "+res);
			}catch(ArithmeticException e){
				System.out.println("Inner try's catch: divide by zero!");
			}
			int value=numbers[2];
		}catch(ArrayIndexOutOfBoundsException e){
			System.out.println();
		}
	}
}
