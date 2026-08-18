package javaqualifier_practice;

public class DomesticProduct extends Product {
double discount;
public double getDiscount() {
	return discount;
}
public void setDiscount(double discount) {
	this.discount=discount;
}

public DomesticProduct(int productid,String productType,int noOfProduct,double perProductPrice,double discount) {
	super(productid, productType,noOfProduct, perProductPrice);
	this.discount=discount; 
}

public double calculateDomesticProductPrice() {
	double total=(perProductPrice*noOfProduct);
	double percent= total * (discount/100); 
	return total - percent;
} 

}
