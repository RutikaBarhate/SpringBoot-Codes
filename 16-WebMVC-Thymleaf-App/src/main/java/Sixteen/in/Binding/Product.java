package Sixteen.in.Binding;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class Product {

	@NotNull(message = "Id is Required")
    private Integer pid;
	@NotNull(message = "Name is Required")
	@Size(min = 3, max = 8)
    private String pname;
	@NotNull(message = "Price is Required")
    private Double price;

    // Getters & Setters
    public Integer getPid() { return pid; }
    public void setPid(Integer pid) { this.pid = pid; }

    public String getPname() { return pname; }
    public void setPname(String pname) { this.pname = pname; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    @Override
    public String toString() {
        return "Product [pid=" + pid + ", pname=" + pname + ", price=" + price + "]";
    }
}
