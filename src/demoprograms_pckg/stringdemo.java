package demoprograms_pckg;

public class stringdemo extends Student {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "wel$%(!(come";
		String a = "jana";
//		//palindrome?
//		
//		String rev="";
//		for(int i=a.length()-1;i>=0;i--) {
//			rev+= a.charAt(i);
//		}
//		if (rev.equals(a)) {
//			System.out.println("PALINDROME");
//		} else {
//			System.out.println("NOT A PALINDROME");
//		}
//	}
	
		// remove junk char in string
	String ss[]=s.replace("$");
	System.out.println(ss[0]);
	}
}
