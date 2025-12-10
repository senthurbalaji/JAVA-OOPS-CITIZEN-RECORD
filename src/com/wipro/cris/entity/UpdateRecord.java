package com.wipro.cris.entity;

public class UpdateRecord {
	private String updateId;
	private String citizenId;
	private String date;
	private String description;
	
	public UpdateRecord(String updateId, String citizenId, String date, String description) {
		this.updateId = updateId;
		this.citizenId = citizenId;
		this.date = date;
		this.description = description;
	}
	
	public String getUpdateId() {
		return updateId;
	}
	public void setUpdateId(String updateId) {
		this.updateId = updateId;
	}
	public String getCitizenId() {
		return citizenId;
	}
	public void setCitizenId(String citizenId) {
		this.citizenId = citizenId;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
}
