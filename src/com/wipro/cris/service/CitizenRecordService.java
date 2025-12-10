package com.wipro.cris.service;

import java.util.ArrayList;
import com.wipro.cris.entity.*;
import com.wipro.cris.util.*;

public class CitizenRecordService {

	ArrayList<Citizen> citizens;
	ArrayList<UpdateRecord> updates;

	public CitizenRecordService(ArrayList<Citizen> citizens, ArrayList<UpdateRecord> updates) {
		this.citizens = citizens;
		this.updates = updates;
	}

	public void addCitizen(Citizen c) throws DuplicateCitizenException {
		for (Citizen ct : citizens) {
			if (ct.getCitizenId().equals(c.getCitizenId())) {
				throw new DuplicateCitizenException("Citizen Already Existed");
			}
		}
		citizens.add(c);
	}

	public Citizen findCitizen(String citizenId) throws CitizenNotFoundException {
		for (Citizen c : citizens) {
			if (c.getCitizenId().equals(citizenId)) {
				return c;
			}
		}
		throw new CitizenNotFoundException("Citizen ID Not found");
	}

	public void updateCitizenDetails(String citizenId, String newAddress, String newOccupation)
			throws CitizenNotFoundException, InvalidCitizenOperationException {
		if (newAddress == null || newOccupation == null) {
			throw new InvalidCitizenOperationException("Invalid Address or Occupation");
		}
		for (Citizen ct : citizens) {
			if (ct.getCitizenId().equals(citizenId)) {
				ct.setAddress(newAddress);
				ct.setOccupation(newOccupation);
				System.out.println("The New Address and Occupation was Updated Successfully");
				return;
			}
		}
		throw new CitizenNotFoundException("Citizen ID Not Found");
	}

	public void updateFamilyLink(String citizenId, String parentId) throws CitizenNotFoundException {
		Citizen child = findCitizen(citizenId);
		findCitizen(parentId);
		child.setParentId(parentId);
	}

	public void addUpdateRecord(UpdateRecord record) throws CitizenNotFoundException, InvalidCitizenOperationException {
		if (record.getDescription() == null) {
			throw new InvalidCitizenOperationException("Invalid Record");
		}
		for (Citizen c : citizens) {
			if (c.getCitizenId().equals(record.getCitizenId())) {
				updates.add(record);
				return;
			}
		}
		throw new CitizenNotFoundException("Citizen ID Not Found");
	}

	public ArrayList<UpdateRecord> getUpdateHistory(String citizenId) throws CitizenNotFoundException {
		boolean exists = false;
		for (Citizen ct : citizens) {
			if (ct.getCitizenId().equals(citizenId)) {
				exists = true;
				break;
			}
		}
		if (!exists) {
			throw new CitizenNotFoundException("Citizen ID Not Existed");
		}
		ArrayList<UpdateRecord> list = new ArrayList<>();
		for (UpdateRecord ur : updates) {
			if (ur.getCitizenId().equals(citizenId)) {
				list.add(ur);
			}
		}
		return list;
	}

	public ArrayList<Citizen> getChildren(String parentId) {
		ArrayList<Citizen> result = new ArrayList<>();
		for (Citizen ct : citizens) {
			if (ct.getParentId() != null && ct.getParentId().equals(parentId)) {
				result.add(ct);
			}
		}
		return result;
	}

	public String generateCitizenSummary(String citizenId) throws CitizenNotFoundException {
		Citizen c = findCitizen(citizenId);
		if (c == null) {
			throw new CitizenNotFoundException("Citizen ID Not format");
		}
		String parentName = "None";
		if (c.getParentId() != null) {
			parentName = findCitizen(c.getParentId()).getName();
		} else {
			parentName = null;
		}
		ArrayList<UpdateRecord> history = getUpdateHistory(citizenId);
		return "Citizen ID: " + c.getCitizenId() + "\nName: " + c.getName() + "\nAge: " + c.getAge() + "\nAddress: "
				+ c.getAddress() + "\nOccupation: " + c.getOccupation() + "\nParent: " + parentName
				+ "\nTotal Updates: " + history.size();
	}
}
