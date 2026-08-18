package javaqualifier_practice;

public class DepositorInfo {

	String accountNumber;
	String depositType;
	int noOfyears;
	double depositAmount;
	
	public DepositorInfo(String accountNumber,String depositType,int noOfyears,double depositAmount) {
		this.accountNumber=accountNumber;
		this.depositType=depositType; 
		this.noOfyears=noOfyears;
		this.depositAmount=depositAmount;
		  
	}  
	

	public double calculateTotalAmountOfReturns() {
		double rateofinterest = 0;
		if(!(depositAmount>0 && noOfyears>0)) {
			return -1; 
		} 
		
		if(depositType.equalsIgnoreCase("Savings")) {
			rateofinterest = (depositAmount*5)/100;
		} else if (depositType.equalsIgnoreCase("Fixeddeposit")) {
			rateofinterest = (depositAmount*10)/100;
		} else if (depositType.equalsIgnoreCase("Recurringdeposit")) {
			rateofinterest = (depositAmount*15)/100;
		} else if (depositType.equalsIgnoreCase("SpecialPurposedeposit")) {
			rateofinterest = (depositAmount*20)/100;
		}else {
			return -1; 
		
		}
		
		return (depositAmount+rateofinterest)*noOfyears;
		
	}
}
