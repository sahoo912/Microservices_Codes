package com.example.customer.entity;


import jakarta.persistence.*;

/**
 * Entity representing Customer data.
 * Stores personal and address-related details.
 */
@Entity
@Table(name = "customers")

public class Customer {
	public Customer() {
		
	}

    /**
     * Primary key - Auto Generated
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * First Name of customer
     */
    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;

    /**
     * Last Name of customer
     */
    @Column(name = "last_name", nullable = false, length = 100)
    private String lastName;

    /**
     * Nick name (optional)
     */
    @Column(name = "nick_name", length = 100)
    private String nickName;

    /**
     * Gender (M/F)
     */
    @Column(nullable = false, length = 1)
    private String sex;

    /**
     * Age of customer
     */
    @Column(nullable = false)
    private Integer age;

    /**
     * Qualification details
     */
    @Column(nullable = false, length = 100)
    private String qualification;

    /**
     * Username from User Profile Service (FK logical mapping)
     */
    @Column(nullable = false, length = 100)
    private String username;

    // ------------------- Permanent Address -------------------

    @Column(name = "permanent_house_no", nullable = false, length = 50)
    private String permanentHouseNo;

    @Column(name = "permanent_street", nullable = false, length = 100)
    private String permanentStreet;

    @Column(name = "permanent_landmark", nullable = false, length = 100)
    private String permanentLandmark;

    @Column(name = "permanent_city", nullable = false, length = 100)
    private String permanentCity;

    @Column(name = "permanent_state", nullable = false, length = 100)
    private String permanentState;

    @Column(name = "permanent_pin", nullable = false, length = 250)
    private String permanentPin;

    // ------------------- Communication Address -------------------

    @Column(name = "communication_house_no", nullable = false, length = 50)
    private String communicationHouseNo;

    @Column(name = "communication_street", nullable = false, length = 100)
    private String communicationStreet;

    @Column(name = "communication_landmark", nullable = false, length = 100)
    private String communicationLandmark;

    @Column(name = "communication_city", nullable = false, length = 100)
    private String communicationCity;

    @Column(name = "communication_state", nullable = false, length = 100)
    private String communicationState;

    @Column(name = "communication_pin", nullable = false, length = 250)
    private String communicationPin;

    /**
     * Additional notes (optional)
     */
    @Column(length = 250)
    private String notes;

	public Customer(Long id, String firstName, String lastName, String nickName, String sex, Integer age,
			String qualification, String username, String permanentHouseNo, String permanentStreet,
			String permanentLandmark, String permanentCity, String permanentState, String permanentPin,
			String communicationHouseNo, String communicationStreet, String communicationLandmark,
			String communicationCity, String communicationState, String communicationPin, String notes) {
		super();
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
		this.nickName = nickName;
		this.sex = sex;
		this.age = age;
		this.qualification = qualification;
		this.username = username;
		this.permanentHouseNo = permanentHouseNo;
		this.permanentStreet = permanentStreet;
		this.permanentLandmark = permanentLandmark;
		this.permanentCity = permanentCity;
		this.permanentState = permanentState;
		this.permanentPin = permanentPin;
		this.communicationHouseNo = communicationHouseNo;
		this.communicationStreet = communicationStreet;
		this.communicationLandmark = communicationLandmark;
		this.communicationCity = communicationCity;
		this.communicationState = communicationState;
		this.communicationPin = communicationPin;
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

	public String getPermanentHouseNo() {
		return permanentHouseNo;
	}

	public void setPermanentHouseNo(String permanentHouseNo) {
		this.permanentHouseNo = permanentHouseNo;
	}

	public String getPermanentStreet() {
		return permanentStreet;
	}

	public void setPermanentStreet(String permanentStreet) {
		this.permanentStreet = permanentStreet;
	}

	public String getPermanentLandmark() {
		return permanentLandmark;
	}

	public void setPermanentLandmark(String permanentLandmark) {
		this.permanentLandmark = permanentLandmark;
	}

	public String getPermanentCity() {
		return permanentCity;
	}

	public void setPermanentCity(String permanentCity) {
		this.permanentCity = permanentCity;
	}

	public String getPermanentState() {
		return permanentState;
	}

	public void setPermanentState(String permanentState) {
		this.permanentState = permanentState;
	}

	public String getPermanentPin() {
		return permanentPin;
	}

	public void setPermanentPin(String permanentPin) {
		this.permanentPin = permanentPin;
	}

	public String getCommunicationHouseNo() {
		return communicationHouseNo;
	}

	public void setCommunicationHouseNo(String communicationHouseNo) {
		this.communicationHouseNo = communicationHouseNo;
	}

	public String getCommunicationStreet() {
		return communicationStreet;
	}

	public void setCommunicationStreet(String communicationStreet) {
		this.communicationStreet = communicationStreet;
	}

	public String getCommunicationLandmark() {
		return communicationLandmark;
	}

	public void setCommunicationLandmark(String communicationLandmark) {
		this.communicationLandmark = communicationLandmark;
	}

	public String getCommunicationCity() {
		return communicationCity;
	}

	public void setCommunicationCity(String communicationCity) {
		this.communicationCity = communicationCity;
	}

	public String getCommunicationState() {
		return communicationState;
	}

	public void setCommunicationState(String communicationState) {
		this.communicationState = communicationState;
	}

	public String getCommunicationPin() {
		return communicationPin;
	}

	public void setCommunicationPin(String communicationPin) {
		this.communicationPin = communicationPin;
	}

	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}

	@Override
	public String toString() {
		return "Customer [id=" + id + ", firstName=" + firstName + ", lastName=" + lastName + ", nickName=" + nickName
				+ ", sex=" + sex + ", age=" + age + ", qualification=" + qualification + ", username=" + username
				+ ", permanentHouseNo=" + permanentHouseNo + ", permanentStreet=" + permanentStreet
				+ ", permanentLandmark=" + permanentLandmark + ", permanentCity=" + permanentCity + ", permanentState="
				+ permanentState + ", permanentPin=" + permanentPin + ", communicationHouseNo=" + communicationHouseNo
				+ ", communicationStreet=" + communicationStreet + ", communicationLandmark=" + communicationLandmark
				+ ", communicationCity=" + communicationCity + ", communicationState=" + communicationState
				+ ", communicationPin=" + communicationPin + ", notes=" + notes + "]";
	}
    
    
    
}

