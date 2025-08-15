package Day_6;

public class Throw_throws {

	public static void checkAge(int age) {
		if(age<18)
		{
			throw new IllegalArgumentException("Access denied – You must be at least 18 years old...");
		}else {
			System.out.println("Access granted – You are eligible to cast a vote!");
		}
	}
	
	public static void main(String[] args) {
		try {
			checkAge(19);
		}catch(IllegalArgumentException e){
			System.out.println("Exception caught: "+e.getMessage());
		}
		System.out.println("Program continous...");
	}
}
