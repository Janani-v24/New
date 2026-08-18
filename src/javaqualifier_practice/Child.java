package javaqualifier_practice;

public class Child {

	String name;
	char gender;
	int age;
	double ticketcharge;
	
	public Child(String name,char gender, int age,double ticketcharge) {
		this.name=name;
		this.gender=gender;
		this.age=age;
		this.ticketcharge=ticketcharge;
	}
	
	public String getName() {
		return name;
	} 
	public void setName(String name) {
		this.name=name;
	}
	
	public char getGender() {return gender;}
	public void setGender(char gender) {this.gender=gender;}
	
	public int getAge() {return age;}
	public void setAge(int age) {this.age=age;}
	public double getTicketcharge() {return ticketcharge;}
	public void  setTicketcharge(double ticketcharge) {
		this.ticketcharge=ticketcharge;
		}
	
	
//	if(!(age>4 && age<18)) {
//		System.out.println("Invalid child details");
//	}
//	if(!(gender=='M' || gender=='F')) {
//		System.out.println("Invalid child details");
//	} 
//	if(!(ticketcharge>0)) {
//		System.out.println("Invalid child details");
//	}
	
	public double calculateTicketCharge() {
		
		int discount = 0;
 
		if(age>4 && age<11) {
			discount=45;
		}else if(age>10 && age<14) { 
			discount=55;
		} else if(age>13 && age<18) {
			discount=65;
		}
		return ticketcharge - ((ticketcharge*discount)/100);
//		return ticketcharge-ddiscount; 
	}
	
}
