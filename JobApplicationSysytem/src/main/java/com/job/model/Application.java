package com.job.model;

public class Application {

    private int applicationId;
    private String applicantname;
    private String position;
    private String email;
    private String status;

    public Application() {}

    public Application(int applicationId, String applicantname, String position, String email, String status) {
        this.applicationId = applicationId;
        this.applicantname = applicantname;
        this.position = position;
        this.email = email;
        this.status = status;
    }

    public int getApplicationId() { return applicationId; }
    public void setApplicationId(int applicationId) { this.applicationId = applicationId; }

    public String getApplicantname() { return applicantname; }
    public void setApplicantname(String applicantname) { this.applicantname = applicantname; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}