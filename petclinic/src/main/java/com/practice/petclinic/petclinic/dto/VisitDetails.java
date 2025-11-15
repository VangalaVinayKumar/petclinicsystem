package com.practice.petclinic.petclinic.dto;

import java.sql.Date;

public class VisitDetails {
	
	
	private Date date;
    private String description;
    
	public VisitDetails() {
		super();
	}

	public VisitDetails(Date date, String description) {
		super();
		this.date = date;
		this.description = description;
	}

	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Override
	public String toString() {
		return "VisitDetails [date=" + date + ", description=" + description + "]";
	}
    
    
}
