package demoprograms_pckg;

public class methodoverload_constructoroverload {
	
	double weight,height;
	
	double display() {
		return (weight*height);
	}
	
	void display(int radius) {
		System.out.println(radius*radius);
	}
	
	void display(double side,double weight) {
		System.out.println(side*side*side*side+weight);
	}

	//constuctor
	
	methodoverload_constructoroverload(){
		System.out.println("constructor");
	}
	
	methodoverload_constructoroverload(int a,int b){
		System.out.println(a+b);
	}
	
	methodoverload_constructoroverload(double jan,double log, int anu){
		System.out.println(jan+log+anu);
	}
	public static void main(String[] args) {
		methodoverload_constructoroverload oc = new methodoverload_constructoroverload(7,7,8);
		//oc.display(12);
		//oc.display(30.0, 55.0);
		
		
		
		
		
	}

}
