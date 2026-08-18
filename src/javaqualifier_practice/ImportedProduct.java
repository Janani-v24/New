package javaqualifier_practice;

public class ImportedProduct extends Product {

	double additionalTax;
	
	public double getAdditionaltax() {
		return additionalTax;
	}
	public void setAdditionaltax(double additionalTax) {
		this.additionalTax=additionalTax;
	}
	
	public ImportedProduct(int productid,String productType,int noOfProduct,double perProductPrice,double additionalTax) {
		super(productid, productType, noOfProduct,perProductPrice);
		this.additionalTax=additionalTax;
	}
	
	public double calculateImportedProductPrice() {
		return (perProductPrice*noOfProduct)+additionalTax;
	}
	
}