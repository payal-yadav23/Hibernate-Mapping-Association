package com.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Customer {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int cust_id;
	private String cName;
	private int age;
	private String gender;

	@OneToOne
	AdhaarCard aCard;

	public Customer(int cust_id, String cName, int age, String gender, AdhaarCard aCard) {
		super();
		this.cust_id = cust_id;
		this.cName = cName;
		this.age = age;
		this.gender = gender;
		this.aCard = aCard;
	}

	public Customer() {
		super();
		// TODO Auto-generated constructor stub
	}

	public int getCust_id() {
		return cust_id;
	}

	public void setCust_id(int cust_id) {
		this.cust_id = cust_id;
	}

	public String getcName() {
		return cName;
	}

	public void setcName(String cName) {
		this.cName = cName;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public AdhaarCard getaCard() {
		return aCard;
	}

	public void setaCard(AdhaarCard aCard) {
		this.aCard = aCard;
	}

	@Override
	public String toString() {
		return "Customer [cust_id=" + cust_id + ", cName=" + cName + ", age=" + age + ", gender=" + gender + ", aCard="
				+ aCard + "]";
	}

}
