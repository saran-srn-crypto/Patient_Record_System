package com.wipro.prs.entity;

public class VisitRecord {
    private String visitId;
    private String patientId;
    private String visitDate;
    private String doctorName;
    private String diagnosis;

    public VisitRecord(String visitId, String patientId, String visitDate, String doctorName, String Diagonis) {
        this.visitId = visitId;
        this.patientId = patientId;
        this.visitDate = visitDate;
        this.doctorName = doctorName;
        this.diagnosis = Diagonis;
    }

    public String getVisitId() { return visitId; }
    public String getPatientId() { return patientId; }
    public String getVisitDate() { return visitDate; }
    public String getDoctorName() { return doctorName; }
    public String getDiagnosis() { return diagnosis; }
}