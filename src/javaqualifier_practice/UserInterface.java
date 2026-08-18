package javaqualifier_practice;

import java.util.Scanner;

public class UserInterface {
	
	public static Student extractDetails(String sdtls) {
	String[] details= sdtls.split(":");
	String sname = details[0].trim();
	int standard = Integer.parseInt(details[1].trim());
	double mark = Double.parseDouble(details[2].trim());
	double fees = Double.parseDouble(details[3].trim());
	  
	return new Student(sname,standard,mark,fees);
}
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the student details");
		String sdetls= sc.nextLine();
//		sc.nextLine();
		Student s=extractDetails(sdetls);  
		
		System.out.println("Name: "+s.getName());
		System.out.println("Standard: "+s.getStandard());
		System.out.println("Mark: "+s.getMark());
		System.out.println("Fees: "+s.getFee());
		double fees= s.calculateDeductedFee();
		System.out.println("Deducted fees: "+fees);
		
	

	}

}
