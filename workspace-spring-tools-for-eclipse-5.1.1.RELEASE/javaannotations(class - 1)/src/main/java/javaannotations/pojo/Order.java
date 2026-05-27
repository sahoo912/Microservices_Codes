package javaannotations.pojo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
 
@Component
public class Order {
	
	int oid;
	
	// Field Level or Field Injection
	//@Autowired
	Product product;
	
	public Order() {
		oid=1;
		
	}
	
	
	// Constructor Injection
	public Order(int oid,   Product product) {
		super();
		this.oid = oid;
		this.product = product;
	}
 
 
 
	public int getOid() {
		return oid;
	}
 
	public void setOid(int oid) {
		this.oid = oid;
	}
 
	public Product getProduct() {
		return product;
	}
 
	@Autowired // setter injection
	public void setProduct(Product product) {
		this.product = product;
	}
 
	@Override
	public String toString() {
		return "Order [oid=" + oid + ", product=" + product + "]";
	}
	
 
}