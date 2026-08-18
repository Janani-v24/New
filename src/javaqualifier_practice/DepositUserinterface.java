package javaqualifier_practice;

import java.util.*;

public class DepositUserinterface {
		
	public static DepositorInfo extractDetails(String depositordetais) {
		String d[]=depositordetais.split(":");
		
		String acno=d[0].trim();
		String dtype=d[1].trim();
		int years= Integer.parseInt(d[2].trim());
		double damt=Double.parseDouble(d[3].trim());
		return new DepositorInfo(acno,dtype,years,damt);  
	 
		
	} 
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);

		System.out.println("Enter the depositor details");
		String details=sc.nextLine();
		
		DepositorInfo du=extractDetails(details);
		System.out.println("Depositor Details");
		System.out.println("AccountNumber: " + du.accountNumber); 
		System.out.println("Deposit Type: " + du.depositType);
		System.out.println("Number of years: " +du.noOfyears );
		System.out.println("Deposit Amount: "+ du.depositAmount);
		System.out.println("Total Amount of returns: "+ du.calculateTotalAmountOfReturns());
		
	
		}
}
