package javaqualifier_practice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.*;
import java.util.List;
import java.util.Map;

public class Silvermain {

	private Map<String,String> silverMap;
	

	 public Silvermain() {
	        silverMap = new HashMap<>();
	    }

	 public void addSilverMap(String oids, String stypes) {
			silverMap.put(oids, stypes);
			
		}
	 
	public Map<String,String> getSilverMap() {
		return silverMap;
	}
		
	public int findCountOfOrderIdsBAsedOnTheSilverType(String silverType) {
		
		
		int count=0;
		boolean status = false;
		for (String n:silverMap.values()) {
			
			if(n.equalsIgnoreCase(silverType)) {
				count+=1; 
				status = true;
			}
		}
		return count; 
		
	}
	
	public List<String> findOrderIdsBAsedOnTheSilverType(String silverType){
		List<String> orderid = new ArrayList<String>();
		
		for(Map.Entry<String,String> entry : silverMap.entrySet()) {
			if(entry.getValue().equalsIgnoreCase(silverType)) {
				orderid.add(entry.getKey());
			}
			else {
				System.out.println("No Orders were found for the silverType "+silverType); 
			}
		}
		
	   return orderid; 
		 
	}
	
	
	
	
}
