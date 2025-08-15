package Day_6;

public class ExCatchBlock1 {

	public static void main(String[] args) {
		int x=0;
		try {
			x=12/0;
		}catch (ArithmeticException ae) {
			System.out.println("Arithmetic Exception caught hers:"+ae);
			try {
				String str=null;
			}catch (NullPointerException ne) {
				System.out.println("Null Pointer Excpetion occured");
			}
		}finally {
			x=12/2;
			System.out.println("X: "+x+" Finally block executed....");
		}
	}
}
