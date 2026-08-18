package demoprograms_pckg;


interface Shape{
	int length = 10; // final and static
	int width= 20; // final and static
	
	void circle(); // abstract method
	
	default void square() {  //abstrcat methd do not contain body
		System.out.println("this is square - defayult method...");
	}
	
	static void rectangle() {
		System.out.println("this is rectangle - static method...");
	}
	
}


public class interfacejava implements Shape {
	
	public void circle() { //while implementing interface invoke its method along using access specifier
		System.out.println("this is circle - abstract method..");
	}
	
	void triangle() { // method
		System.out.println("this is triangle.....");
	}

	public static void main(String[] args) {
		/*
		//scenario 1 
		interfacejava jana = new interfacejava();
		jana.circle();
		jana.square();
		Shape.rectangle();
		System.out.println(Shape.length+Shape.width);
		//System.out.println(jana.length+jana.width); variable belongs to interface hence access by interface name
*/
		Shape sh = new interfacejava();
		sh.circle();
		sh.square(); // can access only interface method my using this object created for interface, canonto access vriables,only methods
		
	}

}
