package javaqualifier_practice;

import java.util.Scanner;

public class Child_userinterface {

	public static Child extractDetails(String childDetails){
		String[] d=childDetails.split(":");
		String cname=d[0].trim(); 
		char gen=d[1].charAt(0);
		int agee=Integer.parseInt(d[2].trim()); 
		double ticket=Double.parseDouble(d[3].trim());
		if(!(agee>4 && agee<18)) {
			System.out.println("Invalid child details");
			return null; 
		}
		if(!(gen=='M' || gen=='F')) {
			System.out.println("Invalid child details");
			return null;
			
		} 
		
		if(!(ticket>0)) { 
			System.out.println("Invalid child details");
			return null;
		}
		
		return new Child(cname,gen,agee,ticket);
	} 
	public static void main (String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the child details ");
		String details=sc.nextLine();
		
		
		Child c=extractDetails(details);
		
		if(c==null) {
			return;
		} 
		System.out.println("Child Details");
		System.out.println("Name: "+c.getName());
		/*
		 * if(!(c.gender=='M' || c.gen=='F')) {
		 * System.out.println("Invalid child details"); return; }
		 */
		
		System.out.println("Gender: "+c.getGender());
		System.out.println("Age: "+c.getAge());
		System.out.println("Ticket Charge: "+c.calculateTicketCharge()); 
		
	}
}
