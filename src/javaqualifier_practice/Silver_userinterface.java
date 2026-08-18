package javaqualifier_practice;

import java.util.*; 
import java.util.HashMap;
import java.util.Scanner;

public class Silver_userinterface {

	public static void main (String[] args){
		
		Scanner sc=new Scanner(System.in);
		Silvermain sm=new Silvermain();             
		System.out.println("Enter number of records to be added");
		int no=sc.nextInt();
		System.out.println("Enter the records (Order Id: Silver Type)  ");
		
		for(int i=0;i<no;i++) {
			String records=sc.next();
			String[] r=records.split(":");
			String oid=r[0].trim();
			String stype=r[1].trim(); 
			
			sm.addSilverMap(oid, stype);  
		}
		 
		System.out.println("Enter the Silver type to be searched  ");
		String type=sc.next();
		System.out.println("The count of orders based on fine are "+sm.findCountOfOrderIdsBAsedOnTheSilverType(type));
		System.out.println("Enter the Silver type to identify the Order Ids  "); 
		String silvert=sc.next();
		System.out.println("Order Ids based on the sterling are");
		List<String> result = sm.findOrderIdsBAsedOnTheSilverType(silvert);
		for(String x:result) {
			System.out.println(x); 
		}
		
			
		}
		
	
}
