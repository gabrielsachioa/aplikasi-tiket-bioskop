package org.myproject.aplikasitiketbioskop.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import org.myproject.aplikasitiketbioskop.BioskopApp;

import java.io.IOException;

public class OrderController {

    @FXML
    void handleSeat(ActionEvent event) {
        try {
            BioskopApp.openViewWithModal("seat", false);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
