package com.wipro.cris.main;

import java.util.ArrayList;
import com.wipro.cris.entity.*;
import com.wipro.cris.service.CitizenRecordService;

public class Main {
public static void main(String[] args) { 
	ArrayList<Citizen> citizens = new ArrayList<>(); 
	citizens.add(new Citizen("CT001", "Ravi Kumar", 40, "Chennai, TN", "Engineer", null)); 
	citizens.add(new Citizen("CT002", "Maya Ravi", 18, "Chennai, TN", "Student", "CT001")); 
	ArrayList<UpdateRecord> updates = new ArrayList<>(); 
	updates.add(new UpdateRecord("U001", "CT001", "2025-01-10", "Address verified and updated")); 
	CitizenRecordService service = new CitizenRecordService(citizens, updates); 
	try { 
            // Update citizen details 
            service.updateCitizenDetails("CT001", "Bangalore, KA", "Senior Engineer"); 
 
            // Add update record 
            UpdateRecord u2 = new UpdateRecord("U002", "CT001", "2025-08-12", "Occupation updated after promotion"); 
            service.addUpdateRecord(u2); 
 
            // Add child relationship 
            service.updateFamilyLink("CT002", "CT001"); 
 
            // Display update history 
            System.out.println("--- Update History for CT001 ---"); 
            for (UpdateRecord ur : service.getUpdateHistory("CT001")) { 
                System.out.println(ur.getDescription()); 
            } 
 
            // Display children 
            System.out.println("\n--- Children of CT001 ---"); 
            for (Citizen c : service.getChildren("CT001")) { 
                System.out.println(c.getName()); 
            } 
            // Summary 
            System.out.println("\n--- Citizen Summary ---"); 
            System.out.println(service.generateCitizenSummary("CT001")); 
 
        } catch (Exception ex) { 
            System.out.println(ex); 
        } 
    }
}