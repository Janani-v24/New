package demoprograms_pckg;

public class multipleinheritance implements I1,I2 {

	public void m1() {
		System.out.println("this is m1..");
	}
	public void m3() {
		System.out.println("this is m3");
	}
	
	public static void main(String[] args) {
		
		multipleinheritance mi = new multipleinheritance();
		
		mi.m1();
		mi.m3();
		System.out.println(mi.x+" "+ mi.y);
String sentence = "hi  hello welcome";
 String word = "hello";
 String reverseword = new StringBuilder(word).reverse().toString();
 String result = sentence.replace(word, reverseword);
 System.out.println(result);
	}

}
