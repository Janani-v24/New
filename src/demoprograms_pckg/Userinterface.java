package demoprograms_pckg;
import java.util.List;
import java.util.ArrayList;

public class Userinterface {
	
	public static Lock extractDetails(String lockdetails)  {
		String details[]= lockdetails.split(":");
		String lockmodel = details[0];
		int codelen = Integer.parseInt(details[1]);
		int[] code = new int[codelen];
		List <Integer> list1= new ArrayList<>();
		list1.add(Integer.parseInt(details[2]));
		list1.add(Integer.parseInt(details[3]));
		list1.add(Integer.parseInt(details[4]));
		String lockstatus = details[5];
//		for(int c:code)
//		{
//			System.out.print(c);
//		}
		return null;
		
	}
	
	
	public static void main(String[] args) {
		Userinterface ui = new Userinterface();
		Userinterface.extractDetails("nl09:3:9:0:0:locked");
		

	}

}

