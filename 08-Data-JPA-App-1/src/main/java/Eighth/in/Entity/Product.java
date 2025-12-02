package Eighth.in.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Product 
{
	@Id
	@GeneratedValue
	private Integer ProductId;
	private String ProductName;
	private Double ProductPrice;
	
	public Product() 
	{
		super();
	}

	public Product(int productId, String productName, double productPrice)
	{
		super();
		ProductId = productId;
		ProductName = productName;
		ProductPrice = productPrice;
	}

	public int getProductId() {
		return ProductId;
	}

	public void setProductId(int productId) {
		ProductId = productId;
	}

	public String getProductName() {
		return ProductName;
	}

	public void setProductName(String productName) {
		ProductName = productName;
	}

	public double getProductPrice() {
		return ProductPrice;
	}

	public void setProductPrice(double productPrice) {
		ProductPrice = productPrice;
	} 
	
	
	
	
}
