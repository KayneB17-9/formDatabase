package com.example.formdatabase;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import java.time.YearMonth;
import java.util.stream.IntStream;

public class HelloController {
    @FXML
    private ComboBox<String> monthBox;

    @FXML
    private ComboBox<Integer> dayBox;

    @FXML
    private ComboBox<Integer> yearBox;

    @FXML
    public void initialize() {

        monthBox.setItems(FXCollections.observableArrayList(
                "January","February","March","April","May","June",
                "July","August","September","October","November","December"
        ));

        yearBox.setItems(FXCollections.observableArrayList(
                IntStream.rangeClosed(1970, 2050).boxed().toList()
        ));

        dayBox.setItems(FXCollections.observableArrayList(
                IntStream.rangeClosed(1, 31).boxed().toList()
        ));

        monthBox.setOnAction(e -> updateDays());
        yearBox.setOnAction(e -> updateDays());
    }

    private void updateDays() {
        int monthIndex = monthBox.getSelectionModel().getSelectedIndex();
        Integer year = yearBox.getValue();

        if (year != null && monthIndex >= 0) {

            int month = monthIndex + 1;

            int days = YearMonth.of(year, month).lengthOfMonth();

            dayBox.setItems(FXCollections.observableArrayList(
                    IntStream.rangeClosed(1, days).boxed().toList()
            ));
        }
    }}


