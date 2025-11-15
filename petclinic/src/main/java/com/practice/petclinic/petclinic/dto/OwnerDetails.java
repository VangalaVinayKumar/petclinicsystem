package com.practice.petclinic.petclinic.dto;

import java.util.List;


public class OwnerDetails {
	
	private String name;
    private String address;
    private String mobileNumber;
    private List<PetDetails> pets;
    
    
	public OwnerDetails() {
		super();
	}
	public OwnerDetails(String name, String address, String mobileNumber, List<PetDetails> pets) {
		super();
		this.name = name;
		this.address = address;
		this.mobileNumber = mobileNumber;
		this.pets = pets;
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
	public String getMobileNumber() {
		return mobileNumber;
	}
	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}
	public List<PetDetails> getPets() {
		return pets;
	}
	public void setPets(List<PetDetails> pets) {
		this.pets = pets;
	}
	@Override
	public String toString() {
		return "OwnerDetails [name=" + name + ", address=" + address + ", mobileNumber=" + mobileNumber + ", pets="
				+ pets + "]";
	}
    
	
    
}
