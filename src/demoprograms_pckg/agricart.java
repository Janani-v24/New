package demoprograms_pckg;
import java.util.Map;
public class agricart {

	public static void main(String[] args) {
		public agricart(int cropcode,String cropname,double priceinkg,double quantity,
				double governmentperincentive ) {
			super(cropcode,cropname,priceinkg,quantity);
			this.governmentperincentive=governmentperincentive;
		}
	public double calculateprice() {
		return (quantity*price) - governmentperincentive;
	}
	
	public double calculatenonseasonal() {
		return (quantity * price) - (quantity*coldstorage);
	}
	
	
	// 3rd question bank , hashmap
	
	Map bank = new HashMap<>();
	if(accno>0) {
		bank.put(accno, balance);
	}
	
	for (Integer acc : bank.keySet()) {
		//int accn = acc.keySet();
		int bal = acc.get(accno);
		if (bal>minbalance && bal<maxbalance ) {
			System.out.println(accno);
		}
	}
		 
	
	for (Integer accno : bank.keySet()) {

	    int balance = bank.get(accno);   // get balance for this accno

	    if (balance > minbalance && balance < maxbalance) {
	        System.out.println(accno);   // print only accno 
	        
	    }
	}
	}
}

