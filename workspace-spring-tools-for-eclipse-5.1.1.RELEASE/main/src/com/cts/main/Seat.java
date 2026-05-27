package com.cts.main;

import java.util.Objects;

public class Seat {
	private Integer seatNo;
	private String type;
	private Double Price;
	private String passengerName;
	private String gender;
	private static int count = 0;
	private int currSeat;

	public Integer getSeatNo() {
		return seatNo;
	}

	public void setSeatNo(Integer seatNo) {
		this.seatNo = seatNo;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public Double getPrice() {
		return Price;
	}

	public void setPrice(Double price) {
		Price = price;
	}

	public String getPassengerName() {
		return passengerName;
	}

	public void setPassengerName(String passengerName) {
		this.passengerName = passengerName;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public Seat(String[] data) {
		super();
		this.seatNo = Integer.parseInt(data[0]);
		this.type = data[1];
		Price = Double.parseDouble(data[2]);
		this.passengerName = data[3];
		this.gender = data[4];
		count++;
		currSeat=count;
	}

	@Override
	public String toString() {
		
		return "Seat " + currSeat  +"\n" +
				" seat No=" + seatNo + ",\n" +
				" type=" + type +",\n" +
				" Price=" + Price + ",\n" +
				" passengerName="+ passengerName + ",\n"+
				" gender=" + gender + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(seatNo, type);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Seat other = (Seat) obj;
		return Objects.equals(seatNo, other.seatNo) && Objects.equals(type, other.type);
	}
	
	

	
	
	

}
