package demoprograms_pckg;

public class thiskeyword {
	
	int x,y; //class variables
	void setdata(int x, int y){ // local variables
		
		this.x=x;
		this.y=y;
	}

	void display(){
		System.out.println(x+" "+y);
	}
	//static keyword
	static int a= 10;
	int b=20;
// static method can be accessed wthout object creation
	static void m1() {
		System.out.println("static methd");
	}
	
	void m2() {
		System.out.println("non static method");
	}
	
	public static void main(String[] args) {
		
		thiskeyword th = new thiskeyword();
		//th.setdata(10,20);
		//th.display();
//		System.out.println(a);
//		m1();
//		
//		System.out.println(th.b);
//		th.m2();
		
		StringBuffer sb = new StringBuffer("Hi, janani");
		sb.append(" Logesh");
		sb.insert(10," 143");
		sb.replace(2, 4,"O");
		sb.delete(7, 8);
		sb.deleteCharAt(0);
		//sb.reverse();
		System.out.println(sb.capacity());
		sb.length();
		sb.setCharAt(0, 'j');
		
		System.out.println(sb);
	}

}
