package com.Skoglund;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import javafx.scene.control.Label;
import javafx.scene.control.TextField;


public class MemberApplication extends Application {

    private long startTime = 0;
    private boolean running = false;

    @Override
    public void start(Stage stage) {

        Label fnLabel = new Label("Förnamn:");
        TextField fnField = new TextField();

        Label enLabel = new Label("Efternamn:");
        TextField enField = new TextField();

        Label telLabel = new Label("Telefonnummer:");
        TextField telField = new TextField();

        Label adrLabel = new Label("Adress:");
        TextField adrField = new TextField();

        Label savedInfoLabel = new Label("");

        Button saveButton = new Button("Spara medlem");
        saveButton.setOnAction(e -> {
            String info = "Sparad: " + fnField.getText() + " " + enField.getText() +
                    ", " + telField.getText() + ", " + adrField.getText();
            savedInfoLabel.setText(info);
        });

        Label timerLabel = new Label("00:00:00");

        Button startButton = new Button("Start");
        Button stopButton = new Button("Stop");

        AnimationTimer timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                if (running) {
                    long elapsed = (now - startTime) / 1_000_000_000;
                    long h = elapsed / 3600;
                    long m = (elapsed % 3600) / 60;
                    long s = elapsed % 60;
                    timerLabel.setText(
                            String.format("%02d:%02d:%02d", h, m, s)
                    );
                }
            }
        };

        startButton.setOnAction(e -> {
            if (!running) {
                running = true;
                startTime = System.nanoTime();
                timer.start();
            }
        });

        stopButton.setOnAction(e -> running = false);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        grid.add(fnLabel, 0, 0);
        grid.add(fnField, 1, 0);

        grid.add(enLabel, 0, 1);
        grid.add(enField, 1, 1);

        grid.add(telLabel, 0, 2);
        grid.add(telField, 1, 2);

        grid.add(adrLabel, 0, 3);
        grid.add(adrField, 1, 3);

        grid.add(saveButton, 1, 4);

        VBox timerBox = new VBox(10, timerLabel, startButton, stopButton);
        VBox root = new VBox(20, grid, savedInfoLabel, timerBox);

        Scene scene = new Scene(root, 450, 350);
        stage.setScene(scene);
        stage.setTitle("Medlemsformulär med Tidtagarur");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}