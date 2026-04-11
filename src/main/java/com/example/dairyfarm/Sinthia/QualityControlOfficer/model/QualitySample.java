package com.example.dairyfarm.Sinthia.QualityControlOfficer.model;
import java.time.LocalDate;

public class QualitySample {
    private String sampleId;
    private String type;
    private LocalDate testDate;
    private String result;
    private String status;

    public QualitySample(String sampleId, String type, LocalDate testDate, String result, String status) {
        this.sampleId = sampleId;
        this.type = type;
        this.testDate = testDate;
        this.result = result;
        this.status = status;
    }

    public String getSampleId() { return sampleId; }
    public void setSampleId(String sampleId) { this.sampleId = sampleId; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public LocalDate getTestDate() { return testDate; }
    public void setTestDate(LocalDate testDate) { this.testDate = testDate; }
    public String getResult() { return result; }
    public void setResult(String result) { this.result = result; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}