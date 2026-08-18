package demoprograms_pckg;
import java.util.*;
public class vowels_qualifier {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a sentence");
		String sentence = sc.nextLine().toLowerCase();
		String vowels = "";
		List arr = new ArrayList();
		int sum = 0;
		int asci=0;
		for (int i =0;i<sentence.length();i++) {
			char ch = sentence.charAt(i);	
			if (ch==('a') || ch==('e') || ch==('i') || ch==('o') || ch==('u') ) {
 			    asci = (int) ch;
 				sum+=asci; //sum=sum+asci;
 				arr.add(ch);
			}	
		}

		if (!sentence.matches("[a-zA-Z ]+")) {
				System.out.println("invalid sentence");
			}
		else {
			arr.forEach(System.out::print); 
			System.out.print(sum);
//			for(Object s:arr)
//			{
//				System.out.print(s);
//			}
		}
	}

}
