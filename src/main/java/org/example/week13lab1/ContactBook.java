package org.example.week13lab1;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ContactBook extends Application {
    private Stage stage;
    private ListView<String> listView;
    private Label errorLabel;
    private final String FILE_NAME = "contacts.txt";

    @Override
    public void start(Stage Stage) {
        this.stage = Stage;
        errorLabel = new Label();
        errorLabel.setTextFill(Color.RED);

        showScene1();
        Stage.setTitle("Contact Book");
        Stage.show();
    }

    private void showScene1() {
        listView = new ListView<>();
        loadContacts();

        Button addNewB = new Button("Add New");
        addNewB.setOnAction(e -> showScene2());

        Button deleteBtn = new Button("Delete Selected");
        deleteBtn.setOnAction(e -> deleteContact());

        Button refreshBtn = new Button("Refresh");
        refreshBtn.setOnAction(e -> loadContacts());

        HBox controls = new HBox(10, addNewB, deleteBtn, refreshBtn);
        controls.setAlignment(Pos.CENTER);

        VBox root = new VBox(12, new Label("My Contacts"), listView, controls, errorLabel);
        root.setPadding(new Insets(20));

        stage.setScene(new Scene(root, 480, 380));
    }


    private void showScene2() {
        GridPane grid = new GridPane();

         grid.setHgap(10); grid.setVgap(12);
        grid.setPadding(new Insets(20));

        TextField nameF = new TextField();
        TextField phoneF = new TextField();
        TextField emailF = new TextField();

        grid.add(new Label("Name:"), 0, 0); grid.add(nameF, 1, 0);
        grid.add(new Label("Phone:"), 0, 1); grid.add(phoneF, 1, 1);
        grid.add(new Label("Email:"), 0, 2); grid.add(emailF, 1, 2);

        Button saveBtn = new Button("Save");
        saveBtn.setOnAction(e -> saveContact(nameF.getText(), phoneF.getText(), emailF.getText())); // [cite: 62]

        Button cancelBtn = new Button("Cancel");
        cancelBtn.setOnAction(e -> showScene1()); // [cite: 62]

        HBox buttons = new HBox(10, saveBtn, cancelBtn);
        VBox root = new VBox(15, grid, buttons, errorLabel);
        root.setPadding(new Insets(20));

        stage.setScene(new Scene(root, 480, 380)); // [cite: 65]
    }

    private void loadContacts() {
        ObservableList<String> items = FXCollections.observableArrayList();

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split("\\|");
                if (p.length >= 3) {
                    items.add(new Contact(p[0], p[1], p[2]).toString());
                }
            }
            listView.setItems(items);

        } catch (IOException e) {
            errorLabel.setText("Error loading contacts."); // [cite: 65]
        }
    }

    private void saveContact(String name, String phone, String email) {

        if (name.isEmpty() || phone.isEmpty() || email.isEmpty()) {
            errorLabel.setText("All fields are required!");
            return;

        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            Contact c = new Contact(name, phone, email);
            bw.write(c.toFileString());
            bw.newLine();
            showScene1();
        } catch (IOException e) {
            errorLabel.setText("Error saving contact.");
        }
    }

    private void deleteContact() {
        String selected = listView.getSelectionModel().getSelectedItem();
        if (selected == null) return;

        List<String> remainingLines = new ArrayList<>();
        try {

            try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] p = line.split("\\|");
                    Contact c = new Contact(p[0], p[1], p[2]);
                    if (!c.toString().equals(selected)) {
                        remainingLines.add(line);
                    }
                }
            }

            try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
                for (String l : remainingLines) {
                    bw.write(l); bw.newLine();
                }
            }
            loadContacts();
        } catch (IOException e) {
            errorLabel.setText("Error deleting contact.");
        }
    }

    public static void main(String[] args) { launch(args); }
}
