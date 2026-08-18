package Array_demo;

import java.util.Arrays;

public class array1 {
	public static void main (String[] args) {
		
//	//int a[] = new int[4];
//	int b[]= {1,2,3,4,5,6};
//	//System.out.println(Arrays.toString(b));
//	/*for (int x:b) {
//		System.out.println(x);
//	}
//	*/
		/*
		 * int [][]a =new int[3][2]; a[][] = {{10,20},{30,40},{50,60}};
		 * System.out.print((a));
		 */
		
		//  to find duplicates in array
	//int a[]= {10,23,30,13,40,140};
	/*
	 * int num= 10; int count =0; for(int value:a) { if (value == num) { count++; }
	 * } System.out.println("no of times repeated:"+ count);
	 */
	
	/*
	 * for(int num:a) { if(num%2==0) { System.out.println("even"); } else {
	 * System.out.println("odd number "+num); } }
	 */
	int odd=0;
	int even = 0;
//	for (int i =0;i<a.length;i++) {
//		if (a[i]%2==0) {
//			even++;
//			//System.out.println("even ");
//		}
//		else {
//			odd++;
//		}
//	}
	//System.out.println("even "+ even+" "+ "odd "+odd);
	
	//for(int j = a.length-1;j>=0;j--) {
		//System.out.println(a[j]);
	//}
//	int large=0;
//	for(int i=0;i<a.length-1;i++) {
//		for (int j=i+1;j<a.length-1;j++) {
//			if(a[i]<a[j]) {
//				large=a[i];
//			}
//		}	
//		System.out.println(large);
//	}
		
//	String s="abc,123@xyz";
//	String a1[] = s.split(",");
//	String a2[]=a1[1].split("@");
//	//System.out.println(a2[0]);
////	System.out.println(a2[1]);
//	
//	String name= "John kenedy";
//	//System.out.println(name..contains().equalsIgnoreCase("john"));
//	System.out.println(name.replace('J','j').contains("john"));	}
String s = "selenium";
String rev ="";
for(int i=s.length()-1;i>=0;i--) {
	rev=rev+s.charAt(i);
}
System.out.println(rev);

	}
}



