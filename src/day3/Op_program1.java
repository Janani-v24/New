package day3;

import java.util.Scanner;
public class Op_program1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in); 
		System.out.println("Enter Fahrenheit Temparature");
		double fah = sc.nextDouble();
		
		double degree = ((fah - 32) * 5/9);
		System.out.println("Celcius Temperature is "+ String.format("%.2f",degree));
	}

}
