package com.example.dairyfarm.Sinthia.Accountant.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class AccountantDashboardController {

    public void launchBudgetRequest() { openWindow("BudgetRequestView.fxml", "Budget Request"); }
    public void launchPayBill() { openWindow("PayBillView.fxml", "Pay Bill"); }
    public void launchRecordTransaction() { openWindow("RecordTransactionView.fxml", "Transaction Log"); }
    public void launchReports() { openWindow("ReportGeneratorView.fxml", "Financial Reports"); }
    public void launchResource() { openWindow("ResourceRequestView.fxml", "ResourceRequestView Panel"); }
    public void launchSalary() { openWindow("SalaryDisbursementView.fxml", "Salary Panel"); }
    public void launchSpecialOrder() { openWindow("SpecialOrderView.fxml", "SpecialOrderView Panel"); }

    private void openWindow(String fxml, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/dairyfarm/Sinthia/Accountant/" + fxml));
            Stage stage = new Stage();
            stage.setScene(new Scene(loader.load()));
            stage.setTitle(title);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}