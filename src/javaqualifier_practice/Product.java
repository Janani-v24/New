package javaqualifier_practice;

public class Product {

	int productid;
	String productType;
	int noOfProduct;
	double perProductPrice; 
	
	public Product(int productid,String productType,int noOfProduct,double perProductPrice) {
		this.productid=productid;
		this.productType=productType;
		this.noOfProduct=noOfProduct;
		this.perProductPrice=perProductPrice;
	}

	public int getProductid() {
		return productid;
	}

	public void setProductid(int productid) {
		this.productid = productid;
	}

	public String getProductType() {
		return productType;
	}

	public void setProductType(String productType) {
		this.productType = productType;
	}

	public int getNoOfProduct() {
		return noOfProduct;
	}

	public void setNoOfProduct(int noOfProduct) {
		this.noOfProduct = noOfProduct;
	}

	public double getPerProductPrice() {
		return perProductPrice;
	}

	public void setPerProductPrice(double perProductPrice) {
		this.perProductPrice = perProductPrice;
	}
	
	

}
