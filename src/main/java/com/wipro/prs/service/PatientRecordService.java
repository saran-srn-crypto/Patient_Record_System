package com.wipro.prs.service;

import java.util.ArrayList;
import com.wipro.prs.entity.*;
import com.wipro.prs.util.*;

public class PatientRecordService {
    private ArrayList<Patient> patients;
    private ArrayList<VisitRecord> visits;
    private ArrayList<Prescription> prescriptions;

    public PatientRecordService(ArrayList<Patient> patients, ArrayList<VisitRecord> visits, ArrayList<Prescription> prescriptions) {
        this.patients = patients;
        this.visits = visits;
        this.prescriptions = prescriptions;
    }

    public void addVisitRecord(VisitRecord vr) throws PatientNotFoundException, InvalidMedicalRecordException {
        boolean exists = false;
        for (Patient p : patients) {
            if (p.getPatientid().equals(vr.getPatientId())) {
                exists = true;
                break;
            }
        }
        if (!exists) throw new PatientNotFoundException("Patient not found");
        if (vr.getDiagnosis() == null || vr.getDiagnosis().isEmpty()) {
            throw new InvalidMedicalRecordException("Diagnosis cannot be empty");
        }
        visits.add(vr);
    }

    public void addPrescription(Prescription pr) throws VisitNotFoundException, InvalidMedicalRecordException {
        boolean exists = false;
        for (VisitRecord v : visits) {
            if (v.getVisitId().equals(pr.getVisitId())) {
                exists = true;
                break;
            }
        }
        if (!exists) throw new VisitNotFoundException("Visit not found");
        prescriptions.add(pr);
    }

    public ArrayList<VisitRecord> getVisitHistory(String patientId) throws PatientNotFoundException {
        ArrayList<VisitRecord> history = new ArrayList<>();
        for (VisitRecord v : visits) {
            if (v.getPatientId().equals(patientId)) {
                history.add(v);
            }
        }
        return history;
    }

    public ArrayList<Prescription> getPrescriptionsForVisit(String visitId) throws VisitNotFoundException {
        ArrayList<Prescription> result = new ArrayList<>();
        for (Prescription p : prescriptions) {
            if (p.getVisitId().equals(visitId)) {
                result.add(p);
            }
        }
        return result;
    }

    public String generatePatientSummary(String patientId) throws PatientNotFoundException {
        Patient found = null;
        for (Patient p : patients) {
            if (p.getPatientid().equals(patientId)) {
                found = p;
                break;
            }
        }
        if (found == null) throw new PatientNotFoundException("Patient not found");

        int visitCount = 0;
        String lastDiagnosis = "None";
        for (VisitRecord v : visits) {
            if (v.getPatientId().equals(patientId)) {
                visitCount++;
                lastDiagnosis = v.getDiagnosis();
            }
        }

        return "Patient ID: " + found.getPatientid() + 
               "\nName: " + found.getName() + 
               "\nVisit Count: " + visitCount + 
               "\nLast Diagnosis: " + lastDiagnosis;
    }
}