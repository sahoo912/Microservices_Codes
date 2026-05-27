package com.example.customer.dto;


/**
 * DTO for sending customer response.
 */

public class CustomerResponseDto {
	
	public CustomerResponseDto() {
		
	}

    private Long id;
    private String firstName;
    private String lastName;
    private String nickName;
    private String sex;
    private Integer age;
    private String qualification;
    private String username;

    private AddressDto permanentAddress;
    private AddressDto communicationAddress;

    private String notes;

	public CustomerResponseDto(Long id, String firstName, String lastName, String nickName, String sex, Integer age,
			String qualification, String username, AddressDto permanentAddress, AddressDto communicationAddress,
			String notes) {
		super();
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
		this.nickName = nickName;
		this.sex = sex;
		this.age = age;
		this.qualification = qualification;
		this.username = username;
		this.permanentAddress = permanentAddress;
		this.communicationAddress = communicationAddress;
		this.notes = notes;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getNickName() {
		return nickName;
	}

	public void setNickName(String nickName) {
		this.nickName = nickName;
	}

	public String getSex() {
		return sex;
	}

	public void setSex(String sex) {
		this.sex = sex;
	}

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	public String getQualification() {
		return qualification;
	}

	public void setQualification(String qualification) {
		this.qualification = qualification;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public AddressDto getPermanentAddress() {
		return permanentAddress;
	}

	public void setPermanentAddress(AddressDto permanentAddress) {
		this.permanentAddress = permanentAddress;
	}

	public AddressDto getCommunicationAddress() {
		return communicationAddress;
	}

	public void setCommunicationAddress(AddressDto communicationAddress) {
		this.communicationAddress = communicationAddress;
	}

	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}

	@Override
	public String toString() {
		return "CustomerResponseDto [id=" + id + ", firstName=" + firstName + ", lastName=" + lastName + ", nickName="
				+ nickName + ", sex=" + sex + ", age=" + age + ", qualification=" + qualification + ", username="
				+ username + ", permanentAddress=" + permanentAddress + ", communicationAddress=" + communicationAddress
				+ ", notes=" + notes + "]";
	}
    
}
