package org.example.week13lab1;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import java.io.*;
import java.util.ArrayList;

public class FlashcardApp extends Application {

    private ArrayList<Flashcard> cards = new ArrayList<>();
    private int currentIndex = 0;
    private boolean showingAnswer = false;

    private Label indexLabel, cardLabel;

    @Override
    public void start(Stage Stage) {
        loadCards();

        if (cards.isEmpty()) {
            VBox errorBox = new VBox(new Label("No cards found. Add cards to cards.txt and restart."));
            errorBox.setAlignment(Pos.CENTER);
            Stage.setScene(new Scene(errorBox, 480, 300));
            Stage.show();
            return;
        }

        indexLabel = new Label();

        cardLabel = new Label();
        cardLabel.setFont(Font.font("System", FontWeight.BOLD, 20));
        cardLabel.setWrapText(true);
        cardLabel.setTextAlignment(TextAlignment.CENTER);
        cardLabel.setAlignment(Pos.CENTER);
        cardLabel.setPrefSize(400, 150);

        Button flipB = new Button("Flip");
        Button nextB = new Button("Next");
        Button prevB = new Button("Previous");

        flipB.setOnAction(e -> toggleFlip());
        nextB.setOnAction(e -> moveCard(1));
        prevB.setOnAction(e -> moveCard(-1));

        HBox controls = new HBox(10, prevB, flipB, nextB);
        controls.setAlignment(Pos.CENTER);

        VBox root = new VBox(16, indexLabel, cardLabel, controls);
        root.setPadding(new javafx.geometry.Insets(30));
        root.setAlignment(Pos.CENTER);

        updateUI();

        Stage.setTitle("Flashcard Study App");
        Stage.setScene(new Scene(root, 480, 300));
        Stage.show();
    }

    private void loadCards() {
        try (BufferedReader br = new BufferedReader(new FileReader("cards.txt"))) {
            String line;

            while ((line = br.readLine()) != null) {

                String[] parts = line.split(" ", 2);

                if (parts.length == 2) {
                    cards.add(new Flashcard(parts[0], parts[1]));
                }
            }
        } catch (IOException e) {

        }
    }

    private void toggleFlip() {
        showingAnswer = !showingAnswer;
        updateUI();
    }

    private void moveCard(int step) {

        currentIndex = (currentIndex + step + cards.size()) % cards.size();
        showingAnswer = false;
        updateUI();
    }

    private void updateUI() {
        Flashcard current = cards.get(currentIndex);
        indexLabel.setText("Card " + (currentIndex + 1) + " / " + cards.size());

        if (showingAnswer) {

            cardLabel.setText(current.getAnswer());
            cardLabel.setStyle(Flashcard.ANSWER_STYLE);

        } else {

            cardLabel.setText(current.getQuestion());
            cardLabel.setStyle(Flashcard.QUESTION_STYLE);

        }
    }

    public static void main(String[] args) { launch(args); }
}