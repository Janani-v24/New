package javaqualifier_practice;

import java.util.HashSet;
import java.util.List;
import java.util.Scanner;

public class Activity_userinterface {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		 
		System.out.println("Enter the number of students to be added: ");
		int num=sc.nextInt();
		
		System.out.println("Enter student activity details (StudentID:HoursSpent):");
		
		ActivityTracker at=new ActivityTracker();
		for(int i=0;i<num;i++) {
			String details =sc.next();
			at.addActivityDetails(details);
		}
		 
		System.out.println("Enter the minimum activity hours: ");
		int min=sc.nextInt();
		System.out.println("Enter the maximum activity hours:");
		int max=sc.nextInt();
		HashSet<String> result=at.filterStudentsByactivityHours(min, max);
		
		if(result.isEmpty()) {
			System.out.println("No students spent time within the specified hour range");
			return;
		}
		
		System.out.println("Students who spent between "+min+" and "+max+" hours:");
		
		for(String x:result)
			System.out.println(x);
				

	}

} 
