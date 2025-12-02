package Tenth.in.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Product 
{
	
	@Id
	private Integer ProductId;
	private String ProductName;
	private Double ProductPrice;
	
	public Integer getProductId() {
		return ProductId;
	}
	public void setProductId(Integer productId) {
		ProductId = productId;
	}
	public String getProductName() {
		return ProductName;
	}
	public void setProductName(String productName) {
		ProductName = productName;
	}
	public Double getProductPrice() {
		return ProductPrice;
	}
	public void setProductPrice(Double productPrice) {
		ProductPrice = productPrice;
	}
	
	
	
}
