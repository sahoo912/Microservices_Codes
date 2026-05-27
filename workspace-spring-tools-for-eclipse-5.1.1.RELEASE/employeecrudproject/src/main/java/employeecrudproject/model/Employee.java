package employeecrudproject.model;

public class Employee {
	int emp_id;
	int age;
	String emp_name;
	String location;
	
	public Employee() {
		
	}
	
	

	public Employee(int emp_id, int age, String emp_name, String location) {
		super();
		this.emp_id = emp_id;
		this.age = age;
		this.emp_name = emp_name;
		this.location = location;
	}



	public int getEmp_id() {
		return emp_id;
	}

	public void setEmp_id(int emp_id) {
		this.emp_id = emp_id;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getEmp_name() {
		return emp_name;
	}

	public void setEmp_name(String emp_name) {
		this.emp_name = emp_name;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	@Override
	public String toString() {
		return "Employee [emp_id=" + emp_id + ", age=" + age + ", emp_name=" + emp_name + ", location=" + location
				+ "]";
	}
}
