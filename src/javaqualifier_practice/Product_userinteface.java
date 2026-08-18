package javaqualifier_practice;

import java.util.Scanner;

public class Product_userinteface {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter product id");
		int pid=sc.nextInt();
		System.out.println("Enter product type");
		String ptype=sc.next();
		System.out.println("Enter number of products");
		int num=sc.nextInt();
		System.out.println("Enter per product price");
		double price=sc.nextDouble();
		System.out.println("Enter discount percentage");
		double percent=sc.nextDouble();
		DomesticProduct dp=new DomesticProduct(pid,ptype,num,price,percent);
		if(ptype.equalsIgnoreCase("Domesticproduct")) {
		double t=dp.calculateDomesticProductPrice();
		System.out.println("Total Domestic product price = "+t);
		return;
		} else if(ptype.equalsIgnoreCase("ImportedProduct")) {
			System.out.println("enter additional tax");
			double Tax=sc.nextDouble();
			ImportedProduct ip=new ImportedProduct(pid,ptype,num,price,Tax);
			double Ttax=ip.calculateImportedProductPrice();
			System.out.println("Total Imported price = "+Ttax); 
			return; 
		}else {
			System.out.println("Invalid");
			return;
		}
		
	}
}
