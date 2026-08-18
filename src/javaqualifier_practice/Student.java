package javaqualifier_practice;

public class Student {

	String name;
	int standard;
	double mark;
	double fee;
	
	public Student(String name,int standard,double mark,double fee) {
		this.name= name;
		this.standard=standard;
		this.mark=mark;
		this.fee=fee;
	}
	
	public String getName() {return name;}
	public void setName(String name) {
		this.name = name;
	}
	
	public int getStandard() { return standard; }
	public void setStandard(int standard) {
		this.standard=standard;
	}
	
	public double getMark() { return mark;}
	public void setMark(double mark) {
		this.mark=mark;
	}
	public double getFee() {return fee;}
	public void setFee(double fee) {this.fee=fee;}
	
	public double calculateDeductedFee() {
//		double dfee = 0 ;
		double reducefee = 0;
		double deductfee ;
		if(mark>0 && mark<=100) {
			return 0; 
		}
		if(mark>=71 && mark<=80) {
			 reducefee= (fee*20)/100;
//			 return deductfee = fee-reducefee;
		} else if(mark>=81 && mark<=90) {
			 reducefee= (fee*35)/100;
//			 return deductfee = fee-reducefee;
		}else if(mark>=91 && mark<=100) {
			 reducefee= (fee*45)/100;
//			 return deductfee = fee-reducefee;
		}
		deductfee=fee=reducefee;
		return deductfee; 
		
//	  
		
	}	
	
}

