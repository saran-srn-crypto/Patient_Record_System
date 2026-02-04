package com.wipro.prs.main; 
 
import java.util.ArrayList; 
import com.wipro.prs.entity.*; 
import com.wipro.prs.service.PatientRecordService; 
import com.wipro.prs.util.*; 
 
public class main { 
    public static void main(String[] args) { 
 
        ArrayList<Patient> patients = new ArrayList<>(); 
        patients.add(new Patient("P001", "Arun Kumar", 32, "Male")); 
 
        ArrayList<VisitRecord> visits = new ArrayList<>(); 
        visits.add(new VisitRecord("V101", "P001", "2025-08-10", "Dr. Mehta", "Cold and Fever")); 
 
        ArrayList<Prescription> prescriptions = new ArrayList<>(); 
        prescriptions.add(new Prescription("PR001", "V101", "Paracetamol", "1 tablet twice a day", 5)); 
 
        PatientRecordService service = new PatientRecordService(patients, visits, prescriptions); 
 
        try { 
            // Add new visit 
            VisitRecord newVisit = new VisitRecord("V102", "P001", "2025-08-15", "Dr. Singh", "Throat Infection"); 
            service.addVisitRecord(newVisit); 
 
            // Add new prescription 
            Prescription pr2 = new Prescription("PR002", "V102", "Azithromycin", "1 tablet daily", 3); 
            service.addPrescription(pr2); 
 
            // Visit history 
            System.out.println("--- Visit History ---"); 
            for (VisitRecord v : service.getVisitHistory("P001")) { 
                System.out.println(v.getDiagnosis()); 
            } 
 
            // Prescription for a visit 
            System.out.println("--- Prescriptions for V102 ---"); 
            for (Prescription pr : service.getPrescriptionsForVisit("V102")) { 
                System.out.println(pr.getMedicineName()); 
            } 
 
            // Summary 
            System.out.println("\n--- Patient Summary ---"); 
            System.out.println(service.generatePatientSummary("P001")); 
 
        } catch (Exception ex) { 
            System.out.println(ex); 
        } 
    } 
} 
