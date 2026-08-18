package javaqualifier_practice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Flatdetails {
	String flatid;
	String blockname;
	
	private Map<String,String> flatmap=new HashMap<>();
public void addflatdetails(String flatid,String blockname) {
		flatmap.put(flatid, blockname);
	}

public List<String> getTheFlatNumberByBlockName(String blockname){
	List<String> flatids= new ArrayList<>();
	
	for(Map.Entry<String,String> entry: flatmap.entrySet()) {
		if(blockname.equalsIgnoreCase(entry.getValue())) {
			flatids.add(entry.getKey());
		}
	}
	return flatids; 
	
}
}
