import java.util.Scanner;

public class NewEmployee {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		double salary;
		double totalSalary = 0;
		
		for (int i = 1; i<= 500; i++) {
			System.out.println("Enter Employee "+i+ "Salary:- ");
			salary = sc.nextDouble();
			 
			totalSalary = totalSalary + salary;
		}
		System.out.println("Total Salary of 500 Employee: " +totalSalary);
		sc.close();
	}

}
