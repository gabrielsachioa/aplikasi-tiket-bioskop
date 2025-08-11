package org.myproject.aplikasitiketbioskop.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import org.myproject.aplikasitiketbioskop.BioskopApp;

import java.io.IOException;

public class MovieDetailController {

    @FXML
    void handleBack(ActionEvent event) {
        try {
            BioskopApp.setRoot("bioskop", "Bioskop", true);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void handleBookTickets(ActionEvent event) {
        try {
            BioskopApp.setRoot("order", "Beli Ticket", true);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}

