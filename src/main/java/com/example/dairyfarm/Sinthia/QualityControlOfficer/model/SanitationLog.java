package com.example.dairyfarm.Sinthia.QualityControlOfficer.model;
import java.time.LocalDateTime;

public class SanitationLog {
    private String logId;
    private String cleaningMethod;
    private String area;
    private String sanitizedBy;
    private LocalDateTime timestamp;

    public SanitationLog(String logId, String cleaningMethod, String area, String sanitizedBy, LocalDateTime timestamp) {
        this.logId = logId;
        this.cleaningMethod = cleaningMethod;
        this.area = area;
        this.sanitizedBy = sanitizedBy;
        this.timestamp = timestamp;
    }

    public String getLogId() { return logId; }
    public String getCleaningMethod() { return cleaningMethod; }
    public String getArea() { return area; }
    public String getSanitizedBy() { return sanitizedBy; }
    public LocalDateTime getTimestamp() { return timestamp; }
}