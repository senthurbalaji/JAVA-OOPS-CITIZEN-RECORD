package com.wipro.cris.entity;

public class Citizen {
	private String citizenId;
	private String name;
	private int age;
	private String address;
	private String occupation;
	private String parentId;
	
	
	public Citizen(String citizenId, String name, int age, String address, String occupation, String parentId) {
		this.citizenId = citizenId;
		this.name = name;
		this.age = age;
		this.address = address;
		this.occupation = occupation;
		this.parentId = parentId;
	}
	
	public String getCitizenId() {
		return citizenId;
	}
	public void setCitizenId(String citizenId) {
		this.citizenId = citizenId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getOccupation() {
		return occupation;
	}
	public void setOccupation(String occupation) {
		this.occupation = occupation;
	}
	public String getParentId() {
		return parentId;
	}
	public void setParentId(String parentId) {
		this.parentId = parentId;
	}

	@Override
	public String toString() {
		return "Citizen [citizenId=" + citizenId + ", name=" + name + ", age=" + age + ", address=" + address
				+ ", occupation=" + occupation + ", parentId=" + parentId + "]";
	}

}
