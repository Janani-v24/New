package javaqualifier_practice;

import java.util.Scanner;

public class Userface {
	
		public static BurgerInfo extractDetails(String burgerDetails) {
			String[] bdtls= burgerDetails.split(":");
			
			String bname = bdtls[0].trim();
			int bno=Integer.parseInt(bdtls[1].trim());
			String bvariety = bdtls[2].trim();
			double bprice = Double.parseDouble(bdtls[3].trim());
			
			BurgerInfo bi=new BurgerInfo(bname,bno,bvariety,bprice);
			return bi; // old way??
			//return new BurgerInfo(bname,bno,bvariety,bprice);  new way???/ 
	
	} 
		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter the burger details");
			String burgerdetails= sc.nextLine();  
			 
			BurgerInfo Bi = extractDetails(burgerdetails);
	//extra 
		 double totalprice= Bi.calculateTotalBurgerPrice();
			if(totalprice==-1) {
				System.out.println("Invalid burger details");
				return;
			}
			
			System.out.println("Burger Name:"+ Bi.getBurgerName());

			System.out.println("Burger Details");
			System.out.println("Number of Burger: "+Bi.getNoofBurger());
			System.out.println("Burger Variety: "+Bi.getBurgerVariety());
			
			System.out.println("Burger Price: "+Bi.getBurgerPrice());
			System.out.println("Total Burger Price to be paid: "+ totalprice);
			
		}

}
