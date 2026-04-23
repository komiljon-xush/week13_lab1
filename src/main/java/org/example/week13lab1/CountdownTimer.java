package org.example.week13lab1;

import javafx.animation.*;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.util.Duration;

public class CountdownTimer extends Application {
    private int remainingSec = 0;
    private Timeline timeline;
    private Label timeLabel, errorLabel;
    private TextField inputField;
    private Button pauseResumeB;
    private FadeTransition fade;

    @Override
    public void start(Stage primaryStage) {

        inputField = new TextField();
        inputField.setPromptText("Enter minutes");
        inputField.setMaxWidth(150);

        errorLabel = new Label();
        errorLabel.setTextFill(Color.RED);

        Button startBtn = new Button("Start");
        startBtn.setOnAction(e -> startTimer());

        timeLabel = new Label("00:00");
        timeLabel.setFont(Font.font("Monospaced", FontWeight.BOLD, 52));

        pauseResumeB = new Button("Pause");
        pauseResumeB.setOnAction(e -> togglePause());

        Button resetBtn = new Button("Reset");
        resetBtn.setOnAction(e -> resetTimer());

        fade = new FadeTransition(Duration.seconds(0.5), timeLabel);

        fade.setFromValue(1.0);
        fade.setToValue(0.1);
        fade.setAutoReverse(true);
        fade.setCycleCount(Animation.INDEFINITE);

        VBox root = new VBox(16, inputField, errorLabel, startBtn, timeLabel, pauseResumeB, resetBtn);

        root.setPadding(new Insets(30));
        root.setAlignment(Pos.CENTER);

        primaryStage.setTitle("Countdown Timer");
        primaryStage.setScene(new Scene(root, 340, 260));
        primaryStage.show();
    }

    private void startTimer() {
        try {
            int minutes = Integer.parseInt(inputField.getText().trim());
            if (minutes <= 0) throw new NumberFormatException();

            remainingSec = minutes * 60;
             errorLabel.setText("");

             stopAnimations();

            timeLabel.setText(TimerLogic.formatTime(remainingSec));
            timeLabel.setTextFill(Color.BLACK);

            if (timeline != null) timeline.stop();

            timeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> tick()));
            timeline.setCycleCount(Animation.INDEFINITE);
            timeline.play();

            pauseResumeB.setText("Pause");

        } catch (NumberFormatException e) {

            errorLabel.setText("Invalid or ≤0 minutes!");

        }
    }
    private void tick() {
        if (remainingSec > 0) {
            remainingSec--;
            timeLabel.setText(TimerLogic.formatTime(remainingSec));
        } else {

            timeline.stop();
            timeLabel.setTextFill(Color.RED);

            fade.play();
        }
    }

    private void togglePause() {
        if (timeline != null) {
            if (timeline.getStatus() == Animation.Status.RUNNING) {
                timeline.pause();

                pauseResumeB.setText("Resume");
            } else {
                timeline.play();

                pauseResumeB.setText("Pause");
            }
        }
    }

    private void resetTimer() {
        if (timeline != null) timeline.stop();

        stopAnimations();

        remainingSec = 0;

        timeLabel.setText("00:00");
        timeLabel.setTextFill(Color.BLACK);

        inputField.clear();
    }

    private void stopAnimations() {
        fade.stop();
        timeLabel.setOpacity(1.0);
    }

    public static void main(String[] args) { launch(args); }
}