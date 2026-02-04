package com.wipro.prs.entity;

public class Patient {
    private String patientid;
    private String name;
    private int age;
    private String gender;

    public Patient(String patientid, String name, int age, String gender) {
        this.patientid = patientid;
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    public String getPatientId() {
        return patientid;
    }

    public String getPatientid() { return patientid; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getGender() { return gender; }
}