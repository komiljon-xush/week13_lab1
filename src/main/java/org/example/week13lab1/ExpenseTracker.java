package org.example.week13lab1;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import java.io.*;

public class ExpenseTracker extends Application {
    private TextField categoryField, amountField, noteField;
    private Label statusLabel;
    private TextArea summaryArea;

    @Override
    public void start(Stage primaryStage) {

        GridPane grid = new GridPane();

        grid.setHgap(10);
        grid.setVgap(12);
        grid.setPadding(new Insets(20));

        categoryField = new TextField();
        amountField = new TextField();
        noteField = new TextField();

        grid.add(new Label("Category:"), 0, 0);
        grid.add(categoryField, 1, 0);
        grid.add(new Label("Amount:"), 0, 1);
        grid.add(amountField, 1, 1);
        grid.add(new Label("Note:"), 0, 2);
        grid.add(noteField, 1, 2);

        Button addButton = new Button("Add Expense");
        Button showSummaryButton = new Button("Show Summary");
        Button clearFieldsButton = new Button("Clear Fields");

        statusLabel = new Label();

        addButton.setOnAction(e -> handleAdd());

        showSummaryButton.setOnAction(e -> handleSummary());

        clearFieldsButton.setOnAction(e -> {

            categoryField.clear();
            amountField.clear();
            noteField.clear();
            statusLabel.setText("");
        });

        HBox buttons = new HBox(10, addButton, showSummaryButton, clearFieldsButton);

        buttons.setAlignment(Pos.CENTER);

        summaryArea = new TextArea();
        summaryArea.setEditable(false);

        VBox root = new VBox(12, grid, buttons, statusLabel, summaryArea);
        root.setPadding(new Insets(20));

        primaryStage.setTitle("Expense Tracker");
        primaryStage.setScene(new Scene(root, 460, 420));
        primaryStage.show();
    }

    private void handleAdd() {
        String cat = categoryField.getText().trim();
        String amt = amountField.getText().trim();
        String note = noteField.getText().trim();

        if (cat.isEmpty() || amt.isEmpty()) {
            statusLabel.setText("Error: Missing fields");
            statusLabel.setTextFill(Color.RED);
            return;
        }

        try {
            double amtA = Double.parseDouble(amt);
            Expense exp = new Expense(cat, amtA, note);

            try (BufferedWriter bw = new BufferedWriter(new FileWriter("expenses.txt", true))) {
                bw.write(exp.toFileString());
                bw.newLine();
                statusLabel.setText("Saved!");
                statusLabel.setTextFill(Color.GREEN);
            }
        } catch (Exception e) {
            statusLabel.setText("Error: Invalid Amount");
            statusLabel.setTextFill(Color.RED);
        }
    }

    private void handleSummary() {
        StringBuilder sb = new StringBuilder();
        double total = 0;
        try (BufferedReader br = new BufferedReader(new FileReader("expenses.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split("\\|");
                if (p.length >= 2) {
                    Expense exp = new Expense(p[0], Double.parseDouble(p[1]), p.length > 2 ? p[2] : "");
                    sb.append(exp.toString()).append("\n");
                    total += exp.getAmount();
                }
            }
            sb.append("Total: $").append(String.format("%.2f", total));
            summaryArea.setText(sb.toString());
        } catch (IOException e) {
            statusLabel.setText("Error reading file");
        }
    }

    public static void main(String[] args) { launch(args); }
}