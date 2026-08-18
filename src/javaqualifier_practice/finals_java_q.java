package javaqualifier_practice;

public class finals_java_q {

	public static void main(String[] args) {
//		String s="madam";
//		String rev="";
//		for(int i=s.length()-1;i>=0;i--) {
//			rev+=s.charAt(i);
//		}
//		palindrome
//		for(int i=s.length()-1;i>=0;i--) {
//			rev=rev+s.charAt(i);
//		}
//		if(s.equals(rev)) {
//		System.out.println(rev+" palindrome"); 
//		}else {
//			System.out.println("not a palindrome");
//		}
//		finding largest element
//		int a[]= {2,3,4,2,7};
//		int z=a[0];
//		for(int j:a) {
//			if(j>z) {
//				z=j;   
//			}
//		}
//		System.out.println(z);
//		swap numbers
//		int a=10;
//		int b=20;
//		a=a+b;
//		b=a-b;
//		a=a-b;
//		System.out.println("a: "+a+" b: "+b); 
		
//		String a="anushiya";
//		for(int i =0;i<=a.length()-1;i++) {
//			if()
//		}
		
		int n=10;
		int a=0,b=1;
		System.out.println(a);
		System.out.println(b);
		for(int i=2;i<n;i++) {
			int c=a+b;
			System.out.println(c);   
			a=b;
			b=c;
		}
		
		
	}
} 
 