package demoprograms_pckg;

public class Student {

	/*String name;
	int age;
	
	void displayInfo() {
		System.out.println("Name: "+ name);
		System.out.println("Age: "+age);
	}

	public static void main(String[] args) {
		Student st1 = new Student();
		
		st1.name="Janani";
		st1.age=22;
		st1.displayInfo();
		
		Student s2 = new Student();
		s2.name="Anushya";
		s2.age=21;
		s2.displayInfo();	
	}*/
	
	double length;
	double width;
	 
	double calculateArea() {
		double Area;
	    Area = length*width;
		return Area;
	}

	public static void main(String[] args){
		Student rect = new Student();
		rect.length=3.7;
		rect.width=30.43;
		
		System.out.println("Area of Reactangle "+ String.format("%.2f",rect.calculateArea()));
	}
}
