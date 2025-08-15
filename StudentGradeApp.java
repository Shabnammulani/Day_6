package Day_6;

import java.util.Scanner;

public class StudentGradeApp {

	class GradeException extends Exception {
	    public GradeException(String message) {
	        super(message);
	    }
	}

	public static void main(String[] args) {
		
		try {
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter the number of students: ");
			int numStudents=sc.nextInt();
			
			
			 for (int i = 1; i <= numStudents; i++) {
	                System.out.println("\nStudent " + i + ":");

	                System.out.print("Enter name: ");
	                String name = sc.nextLine();

	                System.out.println();
	                System.out.print("Enter grade (0 - 100): ");
	                int grade = sc.nextInt();
	                
	                try {
	                    validateGrade(grade);
	                    System.out.println("Student " + name + " has a valid grade: " + grade);
	                } catch (GradeException e) {
	                    System.out.println("Error for student " + name + ": " + e.getMessage());
	                }
	            }
			 
		}catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e);
        } finally {
            
	}
	}

	private static void validateGrade(int grade) throws GradeException{
		 if (grade < 0 || grade > 100) {
	           
	        }
		
	}
}
