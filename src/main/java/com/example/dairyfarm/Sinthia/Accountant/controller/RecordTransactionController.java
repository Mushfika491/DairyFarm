package com.example.dairyfarm.Sinthia.Accountant.controller;

import com.example.dairyfarm.Sinthia.Accountant.model.Accountant;
import com.example.dairyfarm.Sinthia.Accountant.model.Transaction;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class RecordTransactionController {
    @FXML private Button addTransactionBtn;
    @FXML private TableView<Transaction> transactionTable;
    @FXML private ComboBox<String> categoryBox;
    @FXML private DatePicker datePicker;
    @FXML private TextField amountField;

    @FXML
    public void initialize() {
        // Initialize Table Columns
        TableColumn<Transaction, Double> amtCol = new TableColumn<>("Amount");
        amtCol.setCellValueFactory(new PropertyValueFactory<>("amount"));

        TableColumn<Transaction, String> catCol = new TableColumn<>("Category");
        catCol.setCellValueFactory(new PropertyValueFactory<>("category"));

        transactionTable.getColumns().setAll(amtCol, catCol);
        transactionTable.setItems((ObservableList<Transaction>) Accountant.transactions); // Bind to static list

        categoryBox.getItems().addAll("Sales", "Utility", "Feed", "Maintenance");

        addTransactionBtn.setOnAction(e -> {
            Accountant.recordTransaction(
                    "TXN-" + System.currentTimeMillis(),
                    Double.parseDouble(amountField.getText()),
                    datePicker.getValue(),
                    categoryBox.getValue()
            );
        });
    }
}