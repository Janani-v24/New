package demoprograms_pckg;

import java.util.List;
import java.util.ArrayList;

public class ArrayListcls {

	public static void main(String[] args) {
		
		// array list declaration homogeneous data 2 ways
		//ArrayList mylist = new ArrayList();
		
		ArrayList arrlist = new ArrayList();
		arrlist.add(100);
		arrlist.add("Janani");
		arrlist.add("Logeshkumar");
		arrlist.add("muthu");
		arrlist.add("venki");
		arrlist.add("charu");
		arrlist.add(987);
		arrlist.set(0,"chelo");
		arrlist.get(2);
		//arrlist.remove(0);
		System.out.println("before : "+arrlist);
		
		//to delete multiple elemts from arraylist use another list to store the items to
		//delete and remove using first list elemts using secong list elements
		
		
		List myl2 = new ArrayList();
		myl2.add(100);
		myl2.add("Janani");
		arrlist.removeAll(myl2);
		System.out.println("after: "+arrlist);
		
//		for(int i = 0;i<arrlist.size();i++) {
//			System.out.println(arrlist.get(i));
//		}
//		for (a[] x : arrlist) {
//			System.out.println(x);
//		} 
//		
	
	}
}
