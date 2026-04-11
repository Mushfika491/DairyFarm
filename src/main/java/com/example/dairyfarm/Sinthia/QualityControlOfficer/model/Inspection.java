package com.example.dairyfarm.Sinthia.QualityControlOfficer.model;
import java.time.LocalDate;

public class Inspection {
    private String inspectionId;
    private LocalDate date;
    private String area;
    private String status;
    private String findings;

    public Inspection(String inspectionId, LocalDate date, String area, String status, String findings) {
        this.inspectionId = inspectionId;
        this.date = date;
        this.area = area;
        this.status = status;
        this.findings = findings;
    }

    // Getters and Setters
    public String getInspectionId() { return inspectionId; }
    public void setInspectionId(String inspectionId) { this.inspectionId = inspectionId; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public String getArea() { return area; }
    public void setArea(String area) { this.area = area; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getFindings() { return findings; }
    public void setFindings(String findings) { this.findings = findings; }
}