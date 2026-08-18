package javaqualifier_practice;

import java.util.Scanner;

public class Fleet_userinterface {
public static void main(String args[]) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the Vehicle Details");
	String details = sc.next();
	
	try {
	Fleetvehicle fc = Fleetvehicle.verifyVehicleDetails(details);
	System.out.println("Vehicle Details");  
	System.out.println("Vehicle ID: "+ fc.getVehicleid());
	System.out.println("Vehicle Type: "+fc.getVehicleType());
	System.out.println("Fuel Efficiency: "+fc.getFuelEfficiency());
	System.out.println("Max Load Capacity: "+ fc.getMaxLoadCapacity());
	
}catch(Exception e) {
	System.out.println(e.getMessage());
}
}
}
