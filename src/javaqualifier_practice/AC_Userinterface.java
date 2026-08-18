package javaqualifier_practice;

import java.util.Map;
import java.util.Scanner;

public class AC_Userinterface {
	
	public static void main (String[] args) {
	Scanner sc=new Scanner(System.in);
	
	System.out.println("Enter the number of ac details");
	int num=sc.nextInt();
	ACMaintenance ac=new ACMaintenance();
	System.out.println("Enter the details");
	for(int i=0;i<num;i++) {
		String details=sc.next();
		ac.addacdetails(details);
	}
	 System.out.println("Maintenance cost for Acs:");
	 Map<String,Double> result=ac.calculatemaintenanceCost();
	 for(Map.Entry<String,Double> entry: result.entrySet()) {
		 System.out.println("Maintenance ID: "+entry.getKey()+
		 "Net Maintenance cost: "+entry.getValue());
	 }

} 
}
