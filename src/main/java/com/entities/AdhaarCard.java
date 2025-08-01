package com.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class AdhaarCard {

	@Id
	private int adhaarNo;
	private String address;

	public AdhaarCard() {
		super();
		// TODO Auto-generated constructor stub
	}

	public AdhaarCard(int adhaarNo, String address) {
		super();
		this.adhaarNo = adhaarNo;
		this.address = address;
	}

	public int getAdhaarNo() {
		return adhaarNo;
	}

	public void setAdhaarNo(int adhaarNo) {
		this.adhaarNo = adhaarNo;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	@Override
	public String toString() {
		return "AdhaarCard [adhaarNo=" + adhaarNo + ", address=" + address + "]";
	}

}
