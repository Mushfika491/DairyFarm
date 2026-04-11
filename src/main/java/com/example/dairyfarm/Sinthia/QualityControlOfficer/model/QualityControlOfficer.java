package com.example.dairyfarm.Sinthia.QualityControlOfficer.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.time.LocalDate;
import java.time.LocalDateTime;


public class QualityControlOfficer {
    public static ObservableList<BioSecurityRecord> bioRecords = FXCollections.observableArrayList();
    public static ObservableList<CorrectiveAction> correctiveActions = FXCollections.observableArrayList();
    public static ObservableList<Defect> defects = FXCollections.observableArrayList();
    public static ObservableList<Inspection> inspections = FXCollections.observableArrayList();
    public static ObservableList<QualityReport> reports = FXCollections.observableArrayList();
    public static ObservableList<QualitySample> samples = FXCollections.observableArrayList();
    public static ObservableList<SanitationLog> sanitationLogs = FXCollections.observableArrayList();

    public static void submitQualityReport(String reportId, String productName, String testResults, String conclusion, String approvalStatus) {
        reports.add(new QualityReport(reportId, productName, testResults, conclusion, approvalStatus));
    }

    public static void addSanitationLog(String logId, String cleaningMethod, String area, String sanitizedBy, LocalDateTime timestamp) {
        sanitationLogs.add(new SanitationLog(logId, cleaningMethod, area, sanitizedBy, timestamp));
    }

    public static void addBioSecurityRecord(String id, LocalDate date, String officer, String protocol, String obs) {
        bioRecords.add(new BioSecurityRecord(id, date, officer, protocol, obs));
    }

    public static void recordCorrectiveAction(String id, String issueId, String desc, String assigned, String status) {
        correctiveActions.add(new CorrectiveAction(id, issueId, desc, assigned, status));
    }

    public static void logDefect(String id, String type, String severity, String desc) {
        defects.add(new Defect(id, type, severity, desc));
    }

    public static void addInspection(String id, LocalDate date, String officer, String status, String findings) {
        inspections.add(new Inspection(id, date, officer, status, findings));
    }

    public static void addQualitySample(String id, String type, LocalDate date, String result, String status) {
        samples.add(new QualitySample(id, type, date, result, status));
    }
}