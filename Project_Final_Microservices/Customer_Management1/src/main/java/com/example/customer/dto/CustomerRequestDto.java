package com.example.customer.dto;

import jakarta.validation.Valid;

/**
 * DTO for incoming customer request.
 */

public class CustomerRequestDto {
	
	public CustomerRequestDto() {
		
	}

    private String firstName;
    private String lastName;
    private String nickName;
    private String sex;
    private Integer age;
    private String qualification;

    /**
     * Username (FK reference to user profile)
     */
    private String username;
    
    @Valid
    private AddressDto permanentAddress;
    @Valid
    private AddressDto communicationAddress;

    private String notes;

	public CustomerRequestDto(String firstName, String lastName, String nickName, String sex, Integer age,
			String qualification, String username, AddressDto permanentAddress, AddressDto communicationAddress,
			String notes) {
		super();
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
		return "CustomerRequestDto [firstName=" + firstName + ", lastName=" + lastName + ", nickName=" + nickName
				+ ", sex=" + sex + ", age=" + age + ", qualification=" + qualification + ", username=" + username
				+ ", permanentAddress=" + permanentAddress + ", communicationAddress=" + communicationAddress
				+ ", notes=" + notes + "]";
	}
    
    
}
