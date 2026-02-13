package com.example.loancalculator;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) {

        // Create GridPane layout
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(10));
        grid.setHgap(10);
        grid.setVgap(10);

        // Labels
        Label rateLabel = new Label("Annual Interest Rate:");
        Label yearsLabel = new Label("Number of Years:");
        Label loanLabel = new Label("Loan Amount:");
        Label monthlyLabel = new Label("Monthly Payment:");
        Label totalLabel = new Label("Total Payment:");

        // TextFields
        TextField rateField = new TextField();
        TextField yearsField = new TextField();
        TextField loanField = new TextField();
        TextField monthlyField = new TextField();
        TextField totalField = new TextField();

        // Make result fields read-only
        monthlyField.setEditable(false);
        totalField.setEditable(false);

        // Button
        Button computeButton = new Button("Compute Payment");

        // Add to grid
        grid.add(rateLabel, 0, 0);
        grid.add(rateField, 1, 0);

        grid.add(yearsLabel, 0, 1);
        grid.add(yearsField, 1, 1);

        grid.add(loanLabel, 0, 2);
        grid.add(loanField, 1, 2);

        grid.add(monthlyLabel, 0, 3);
        grid.add(monthlyField, 1, 3);

        grid.add(totalLabel, 0, 4);
        grid.add(totalField, 1, 4);

        grid.add(computeButton, 1, 5);

        // Event-driven programming
        computeButton.setOnAction(e -> {
            try {
                double annualRate = Double.parseDouble(rateField.getText());
                int years = Integer.parseInt(yearsField.getText());
                double loanAmount = Double.parseDouble(loanField.getText());

                double monthlyRate = annualRate / 100 / 12;

                double monthlyPayment =
                        loanAmount * monthlyRate /
                                (1 - Math.pow(1 + monthlyRate, -years * 12));

                double totalPayment = monthlyPayment * years * 12;

                monthlyField.setText(String.format("%.2f", monthlyPayment));
                totalField.setText(String.format("%.2f", totalPayment));

            } catch (NumberFormatException ex) {
                monthlyField.setText("Invalid Input");
                totalField.setText("Invalid Input");
            }
        });

        Scene scene = new Scene(grid, 350, 250);
        stage.setTitle("Loan Calculator");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
