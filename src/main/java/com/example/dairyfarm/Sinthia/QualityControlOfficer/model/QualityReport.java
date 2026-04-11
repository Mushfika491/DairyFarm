package com.example.dairyfarm.Sinthia.QualityControlOfficer.model;

public class QualityReport {
    private String reportId;
    private String productName;
    private String testResults;
    private String conclusion;
    private String approvalStatus;

    public QualityReport(String reportId, String productName, String testResults, String conclusion, String approvalStatus) {
        this.reportId = reportId;
        this.productName = productName;
        this.testResults = testResults;
        this.conclusion = conclusion;
        this.approvalStatus = approvalStatus;
    }

    public String getReportId() { return reportId; }
    public void setReportId(String reportId) { this.reportId = reportId; }
    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }
    public String getTestResults() { return testResults; }
    public void setTestResults(String testResults) { this.testResults = testResults; }
    public String getConclusion() { return conclusion; }
    public void setConclusion(String conclusion) { this.conclusion = conclusion; }
    public String getApprovalStatus() { return approvalStatus; }
    public void setApprovalStatus(String approvalStatus) { this.approvalStatus = approvalStatus; }
}