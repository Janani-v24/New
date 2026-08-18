package javaqualifier_practice;

public class BurgerInfo {

	String burgerName;
	int noOfBurger;
	String burgerVariety;
	double burgerPrice; 
	
	
	public BurgerInfo(String burgerName,int noOfBurger,String burgerVariety,double burgerPrice) {
		this.burgerName=burgerName;
		this.noOfBurger=noOfBurger;
		this.burgerVariety=burgerVariety;
		this.burgerPrice= burgerPrice;
	}
	
	public String getBurgerName() {
		return burgerName;
	}
	public void setBurgerName(String burgerName) {
		this.burgerName=burgerName;
	}
	
	public int getNoofBurger() {
		return noOfBurger;
	}
	
	public void setNoofBurger(int noOfBurger) {
		this.noOfBurger=noOfBurger;
	}
	
	public String getBurgerVariety() {
		return burgerVariety;
	}
	
	public double getBurgerPrice() {
		return burgerPrice;
	}
	public void setBurgerPrice(double burgerPrice) {
		this.burgerPrice=burgerPrice;
	}
	
	public double calculateTotalBurgerPrice() {
		
		if(noOfBurger <=0 || (burgerPrice<=0)) {
			return -1;
		}
		
		
		double discount ;
		if (burgerVariety.equals("Mexican Burger")) {
			discount = 2;
		}else if (burgerVariety.equals("Turkish Burger")){
			discount = 3;
		}else if (burgerVariety.equals("Garlic Burger")) {
			discount = 4;
		} else if (burgerVariety.equals("Bean Burger")) {
			discount = 2;
		}else if (burgerVariety.equals("Regular Burger")) {
			discount = 3;
		}else {
			return -1;
		}
		
		
		double price = noOfBurger*(burgerPrice-(burgerPrice*discount)/100);
		return price;
	}
	
}
