package demoprograms_pckg;

import java.util.ArrayList;
import java.util.*;
import java.util.List;
import java.util.Scanner;

public class sumofuniquenumbers {
	
	   public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	 
	        System.out.println("Enter the size of the array");
	        int n = sc.nextInt();
	 
	   
	        if (n <= 0) {
	            System.out.println("Invalid array size");
	            return;
	        }
	 
	        int[] arr = new int[n];
	 
	        System.out.println("Enter the elements");
	        for (int i = 0; i < n; i++) {
	            arr[i] = sc.nextInt();
	            if (arr[i] < 0) {
	                System.out.println("Negative numbers are not allowed");
	                return;
	            }
	        }
	        int sum = 0;
	        boolean found = false; 
	        for (int i = 0; i < n; i++) {
	            int count = 0;
	 
	            for (int j = 0; j < n; j++) {
	                if (arr[i] == arr[j]) {
	                    count++;
	                }
	            }
	 
	            if (count == 1) {
	                sum += arr[i];
	                found = true;
	            }
	        }
	 
	        if (found) {
	            System.out.println(sum);
	        } else {
	            System.out.println("No unique numbers were found in the array");
	        }
	    }
	}

//	public static void main(String[] args) {
//		
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter the size of the array");
//		int size = sc.nextInt();
//		
//		System.out.println("enter the elements");
//		List <Integer> arr = new ArrayList<Integer>();
//		
//		for(int a = 0;a<size;a++) {
//			int element = sc.nextInt();
//			if(element>0)
//			arr.add(element);
//			else
//				System.out.println("Negative numbers are not allowed");
//		}
//		int sum =0;
//		for(int i=0;i<arr.size();i++) {
//			for(int j=i+1;j<arr.size();j++) {
//				if(!arr.get(i).equals(arr.get(j))) {
//					sum+=arr.get(i);
//				} else if(arr.get(i).equals(arr.get(j))){
////					System.out.println("unique number were not found"); 
//					return; 
//				}
//			}
//		}
//		System.out.println("The output is: "+ sum);
////		HashSet<Integer> setelement = new HashSet<Integer>();
////		int sum=0;
////		for(int x:setelement) {
////			sum+=x;
////		}	
//			
//			System.out.println();
//		int a[] = new int[7];
//		int b[][]= new int[4][3];// multi dim array
//		
//
//	}


