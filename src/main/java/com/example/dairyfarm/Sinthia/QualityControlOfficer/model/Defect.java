package com.example.dairyfarm.Sinthia.QualityControlOfficer.model;

public class Defect {
    private String defectId;
    private String type;
    private String severity;
    private String description;

    public Defect(String defectId, String type, String severity, String description) {
        this.defectId = defectId;
        this.type = type;
        this.severity = severity;
        this.description = description;
    }

    public String getDefectId() {
        return defectId;
    }

    public void setDefectId(String defectId) {
        this.defectId = defectId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}