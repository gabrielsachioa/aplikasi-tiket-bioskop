package org.myproject.aplikasitiketbioskop.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import org.myproject.aplikasitiketbioskop.BioskopApp;

import java.io.IOException;

public class BioskopController {

    @FXML
    void handleHome(ActionEvent event) {

    }

    @FXML
    void handleProfile(ActionEvent event) {

    }

    @FXML
    void handleMovies(ActionEvent event) {

    }

    @FXML
    void handleTheatres(ActionEvent event) {

    }

    @FXML
    void handleTickets(ActionEvent event) {

    }


    @FXML
    void handleLogout(ActionEvent event) {
        try {
            BioskopApp.setRoot("login", "Login", false);
        } catch (IOException e ) {
            e.printStackTrace();
        }
    }

    @FXML
    void handleMovieDetail(ActionEvent event) {
        try {
            BioskopApp.setRoot("movie-detail", "Pilih tempat duduk", false);
        } catch (IOException e ) {
            e.printStackTrace();
        }
    }

}
