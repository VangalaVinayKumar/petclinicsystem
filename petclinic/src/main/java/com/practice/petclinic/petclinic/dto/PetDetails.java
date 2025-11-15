package com.practice.petclinic.petclinic.dto;

import java.util.Date;
import java.util.List;


public class PetDetails {
	
	private String name;
    private Date dateOfBirth;
    private String type;
    private List<VisitDetails> visits;
    
	public PetDetails() {
		super();
	}

	public PetDetails(String name, Date dateOfBirth, String type, List<VisitDetails> visits) {
		super();
		this.name = name;
		this.dateOfBirth = dateOfBirth;
		this.type = type;
		this.visits = visits;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Date getDateOfBirth() {
		return dateOfBirth;
	}

	public void setDateOfBirth(Date dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public List<VisitDetails> getVisits() {
		return visits;
	}

	public void setVisits(List<VisitDetails> visits) {
		this.visits = visits;
	}

	@Override
	public String toString() {
		return "PetDetails [name=" + name + ", dateOfBirth=" + dateOfBirth + ", type=" + type + ", visits=" + visits
				+ "]";
	}
    
	
	
}
