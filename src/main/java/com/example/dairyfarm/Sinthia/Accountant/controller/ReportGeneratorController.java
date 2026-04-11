package com.example.dairyfarm.Sinthia.Accountant.controller;

import com.example.dairyfarm.Sinthia.Accountant.model.Accountant;
import com.example.dairyfarm.Sinthia.Accountant.model.Transaction;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class ReportGeneratorController {
    @FXML private TableView<Transaction> transactionTable;
    @FXML private TextArea reportPreviewArea;
    @FXML private Button previewReportBtn, exportPdfBtn, exportExcelBtn;

    @FXML
    public void initialize() {
        transactionTable.setItems((ObservableList<Transaction>) Accountant.transactions);

        previewReportBtn.setOnAction(e -> {
            StringBuilder sb = new StringBuilder("--- Financial Report ---\n");
            for (Transaction t : Accountant.transactions) {
                sb.append(t.getCategory()).append(": $").append(t.getAmount()).append("\n");
            }
            reportPreviewArea.setText(sb.toString());
        });

        exportPdfBtn.setOnAction(e -> System.out.println("Exporting to PDF..."));
        exportExcelBtn.setOnAction(e -> System.out.println("Exporting to Excel..."));
    }
}