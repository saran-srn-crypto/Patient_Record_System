package com.wipro.prs.entity;

public class Prescription {
    private String prescriptionId;
    private String visitId;
    private String medicineName;
    private String dosage;
    private int durationDays; // Changed to int

    public Prescription(String prescriptionId, String visitId, String medicineName, String dosage, int durationDays) {
        this.prescriptionId = prescriptionId;
        this.visitId = visitId;
        this.medicineName = medicineName;
        this.dosage = dosage;
        this.durationDays = durationDays;
    }

    public String getPrescriptionId() { return prescriptionId; }
    public String getVisitId() { return visitId; }
    public String getMedicineName() { return medicineName; }
    public String getDosage() { return dosage; }
    public int getDurationDays() { return durationDays; }
}