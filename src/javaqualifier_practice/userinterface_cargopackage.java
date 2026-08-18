package javaqualifier_practice;
import java.util.*;
public class userinterface_cargopackage {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		
		Cargopackaging cp = new Cargopackaging(); 
		
		System.out.println("Enter the number of packages to add");
		int num= sc.nextInt();
		sc.nextLine();
		System.out.println("Enter the package details");
		for(int i=1;i<=num;i++) { 
			String pdetails = sc.nextLine(); 
			cp.addCargoPackageDetails(pdetails);
//			sc.nextLine();
		}
		System.out.println("Enter the destination to filter: ");
		String dest = sc.nextLine();
		System.out.println("Enter the minimum weight to filter: ");
		double minweight = sc.nextInt();
		System.out.println("Packages to Florida above "+ minweight + " kg: ");
		List<String> result = cp.filtercargoages(dest, minweight);
		 
		for(String s : result)
			System.out.println(s);
		}
}

