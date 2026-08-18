package javaqualifier_practice;

import java.util.HashSet;
import java.util.*;

public class ACMaintenance {
	
	HashSet<String> acset=new HashSet<>();
	
	public void addacdetails(String acDetails) {
		acset.add(acDetails);
	}
	
	public Map<String,Double> calculatemaintenanceCost(){
		Map<String,Double> res=new HashMap<>();
		for(String d: acset) {
			String[] x=d.split(":");
			String id=x[0].trim(); 
			double cost=Double.parseDouble(x[1].trim());
			int discount=15;
			double tcost=cost*discount/100;
			double total = cost - tcost;
			res.put(id,total);
						
		}
		return res;  
		
	}

}
