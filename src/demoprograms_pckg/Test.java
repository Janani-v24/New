package demoprograms_pckg;

public class Test {

	//callbyreference
		int number;
		 
		void m2(Test t) {
			t.number+=10;
			System.out.println("value in the method "+t.number);
		}
		
		public static void main(String[] args) {
			Test test = new Test();
			 
			test.number=200;
			System.out.println("before "+ test.number);
			
			test.m2(test);
			System.out.println("after "+ test.number);
		}
}
