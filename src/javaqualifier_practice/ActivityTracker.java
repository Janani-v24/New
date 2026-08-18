package javaqualifier_practice;

import java.util.HashSet;

public class ActivityTracker {
	private HashSet<String> activitySet=new HashSet<>();
	 
	public void addActivityDetails(String activityDetails) {
		activitySet.add(activityDetails);
	}
	
	public HashSet<String> filterStudentsByactivityHours(int minHours,int maxHours){
		HashSet<String> set = new HashSet<String>();
		
		for(String d:activitySet) {
			String[] dt=d.split(":");
			String id=dt[0];
			int hour=Integer.parseInt(dt[1].trim());
			if(hour>=minHours && hour <=maxHours) {
				set.add(id);
			}
		};
		return set;
		
	}
	
}
