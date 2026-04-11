package com.example.dairyfarm.Sinthia.QualityControlOfficer.model;
import java.time.LocalDate;

public class BioSecurityRecord {
    private String recordId;
    private LocalDate recordDate;
    private String officerName;
    private String protocol;
    private String observations;

    public BioSecurityRecord(String recordId, LocalDate recordDate, String officerName, String protocol, String observations) {
        this.recordId = recordId;
        this.recordDate = recordDate;
        this.officerName = officerName;
        this.protocol = protocol;
        this.observations = observations;
    }

    public String getRecordId() { return recordId; }
    public void setRecordId(String recordId) { this.recordId = recordId; }
    public LocalDate getRecordDate() { return recordDate; }
    public void setRecordDate(LocalDate recordDate) { this.recordDate = recordDate; }
    public String getOfficerName() { return officerName; }
    public void setOfficerName(String officerName) { this.officerName = officerName; }
    public String getProtocol() { return protocol; }
    public void setProtocol(String protocol) { this.protocol = protocol; }
    public String getObservations() { return observations; }
    public void setObservations(String observations) { this.observations = observations; }
}