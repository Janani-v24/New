package demoprograms_pckg;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class suma {

	public static void main(String[] args) {
		
//		StringBuilder s = new StringBuilder("Janani");
//		s.append("logesh");
//		
//		System.out.println(s);
		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter the details"); //Hari:20:5:9:15
//		String details = sc.nextLine();
//		String[] input = details.split(":");
//		
//		String name = input[0];
//		int age = Integer.parseInt(input[1]);
//		int bf = Integer.parseInt(input[2]);
//		int mf = Integer.parseInt(input[3]);
//		int sf = Integer.parseInt(input[4]);
//		
//		if(age!=18 & age<18) {
//			System.out.println(age + " is an invalid age");
//		}
//		
//		if(!(bf>0)){
//		System.out.println(bf+ " is an invalid input");
//		}else if(!(mf>0)) {
//		System.out.println(mf + " is an invalid input");
//		}else if (!(sf>0)) {
//			System.out.println(sf+" is an invalid input");
//		}
//		
//		int total = (bf*10)+(mf*6)+(sf*3);
//		System.out.println(name+" scored "+total+ " points");
		
		//? find prefix in words 
//	System.out.println("Enter the number of strings:");
//	int words = sc.nextInt();
//	sc.nextLine();
////	System.out.println(words); 
//	System.out.println("Enter the strings");
//	String[] sentence= new String[words]; 
//	for(int i=0;i<words;i++) {
//		sentence[i] = sc.nextLine();
//	}
//	String prefix = sentence[0];
//	for(int i=0;i<words;i++) 
//		while(!sentence[i].startsWith(prefix)) {
//			prefix=prefix.substring(0,prefix.length()-1);
//		} 
//	if(!prefix.isEmpty())
//	System.out.println("largest common prefix is: "+prefix);
//	else
//		System.out.println("No common prefix found");
//	
//	System.out.println("prefix is : "+prefix);	
//		
		
		private Map<String,String> silvermap;
		
		public int findcountoforderid(String silvertype) {
			int count=0;
			for(int i = 0;i<silvermap.length();i++) {
				String[] value = silvermap.values();
				if(value[i].equalsIgnoreCase(silvertype)){
					count+=1;
					return silvertype;
				}
				else
					return -1;
			}	
		}	
	
		public List<String>findOrderonsilvertype(String silverType){
			for(int i=0;i<silvermap.length();i++) {
				String[] valuess = silvermap.values();
				if(valuess[i].equals(silverType)) {
					return valuess[i].getKey();
				}
			}
		}
		
		
		List<String> resultlist = new ArrayList<>();
		for(Map.Entry<String,String> entry: silvermap.values()) {
			if(entry.getValue().equalsIgnoreCase(silverType)) {
				resultlist.add(entry.getKey());
			}
		}
		return resultlist;
		
		public FleetVehicle(String vehicleId, String vehicleType,int fuelEfficiency, int maxLoadcapacity) {
			this.vehicleId= vehicleId;
			this.vehicletype = vehicletype;
			this.fuelefficiency = fuelefficiency;
			this.maxloadcapacity = maxloadcapacity;
		}
		
		public string invalidvehicleexception{
			public invalidvehicleexception(String message) {
				super(message);
			}
		}
		
	string.matches("^[VH]\\d{5}$");
	
	vehicleid.matches("^VH/\\d{5}$");
	vehicletyppe.equals("Truck") || vehicleTYpe.equals("Bus") || vehicleType.equals("pickup") || vehicletype.equals("SUV")
	
		
	}

}
