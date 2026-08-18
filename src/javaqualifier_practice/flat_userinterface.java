package javaqualifier_practice;

import java.util.*;

public class flat_userinterface {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		Flatdetails fl=new Flatdetails();
		
		System.out.println("Enter the number of Flat records to be added");
		int num= sc.nextInt();
		System.out.println("Enter the Flat records (Flat Number : Block name");
		for(int i=0;i<num;i++) {
		String details=sc.next();
		String[] d=details.split(":");
		String id=d[0].trim();
		String name=d[1].trim();
		fl.addflatdetails(id,name);
		}
		System.out.println("Enter the block name to find Flat number");
		String bname = sc.next();
		System.out.println("Flat numbers for the given block Oasis are");
		
		
		List<String> result=fl.getTheFlatNumberByBlockName(bname);
		for(String x:result)
			System.out.println(x);
	}
}
