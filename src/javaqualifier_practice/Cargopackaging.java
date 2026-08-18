package javaqualifier_practice;
import java.util.*;
import java.util.List;


public class Cargopackaging {
	
	 private List<String> packagelist= new ArrayList<String>();
	 
	 public void addCargoPackageDetails(String packagedetails) {
			packagelist.add(packagedetails);
	}	
	 
	public List<String> filtercargoages(String destination,double weight) {
			 
			List<String> filtercdls = new ArrayList<String>();
			
			for(String dtls:packagelist) {
			String[] packagedetailss = dtls.split(":");
			 if(packagedetailss.length>=3) {
			String pid= packagedetailss[0].trim();
			String pdest = packagedetailss[1].trim();
			double pweight = Double.parseDouble(packagedetailss[2].trim());
			
			if(destination.equals(pdest) && pweight>weight ) {
				filtercdls.add(pid + " - " + pweight+ " kg ");  
			}
			}
			}
			return filtercdls;
		}
}

