package demoprograms_pckg;

public class wrapperclasses {

	public static void main(String[] args) {
		// primitive data types
		int a = 10;
		double d = 20.4;
		char c = 'A';
		boolean b = true;
		
		// converting primitive into objects called auto boxing	
		Integer ai = a;
		Double db = d;
		Character ch = c;
		Boolean bl = b;
		
		System.out.println(ai +" "+db);
		
		// converting object into primitive type called unboxing
		int aint = ai; 
	
		System.out.println(aint);
	}

}
