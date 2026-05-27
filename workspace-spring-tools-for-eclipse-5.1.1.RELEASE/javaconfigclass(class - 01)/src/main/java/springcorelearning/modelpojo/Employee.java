package springcorelearning.modelpojo;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class Employee implements InitializingBean , DisposableBean{
	int empid;
	String name;
	String address;
	
	public Employee() {
		
	}

	public Employee(int empid, String name, String string) {
		super();
		this.empid = empid;
		this.name = name;
		this.address = string;
	}

	public int getEmpid() {
		return empid;
	}

	public void setEmpid(int empid) {
		this.empid = empid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	@Override
	public String toString() {
		return "Employee [empid=" + empid + ", name=" + name + ", address=" + address + "]";
	}

	@Override
	public void destroy() throws Exception {
		System.out.println("The bean is destroyed...");
	}

	@Override
	public void afterPropertiesSet() throws Exception {
		System.out.println("The bean is created...");
	}
	
	
	
	
}
