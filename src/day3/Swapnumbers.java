package day3;

public class Swapnumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a = 2100;
		int b = 60;
		int c = 5;
		// largest of 3 number 
//		if(a>b) {
//			System.out.println(a+" a is bigger");
//		} else if (b>c) {
//			System.out.println(b+" b is bigger");
//		}else {
//		System.out.println(c+" c is big");
//		}
	
		//leap year
//		if (a%400==0 || a % 4==0 && a%100!=0) {
//			System.out.println("leap year");
//		} else {
//			System.out.println("not a leap year");
//		}
//		
		//factorial of number
		int fact = 1; 
		for(int i=1;i<=c;i++) {
			fact *=i; 
		}
		System.out.println("factorial "+ fact);
	}

}
