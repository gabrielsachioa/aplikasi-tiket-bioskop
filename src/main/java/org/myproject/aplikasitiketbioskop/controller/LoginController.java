package org.myproject.aplikasitiketbioskop.controller;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.HBox;
import org.myproject.aplikasitiketbioskop.BioskopApp;
import org.myproject.aplikasitiketbioskop.manager.UserManager;
import org.myproject.aplikasitiketbioskop.util.DatabaseUtil;

import java.io.IOException;
import java.net.URL;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ResourceBundle;

public class LoginController {
    private static final String CORRECT_EMAIL = "admin@example.com";
    private static final String CORRECT_PASSWORD = "admin";

    @FXML
    private TextField emailField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label lblErrorMessage;

    @FXML
    void handleLogin() {
        String email = emailField.getText();
        String password = passwordField.getText();

        UserManager userManager = new UserManager();
        boolean loginSuccess = userManager.authenticateUser(email, password);

        if (loginSuccess) {
            try {
                // Login berhasil, pindah ke halaman utama
                BioskopApp.setRoot("bioskop", "Bioskop", true);
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            lblErrorMessage.setVisible(true);
            lblErrorMessage.setText("Email/Password incorrect");
        }
    }

    @FXML
    void handleOpenForgetPassword(ActionEvent event) {
        try {
            BioskopApp.setRoot("forget_password", "Lupa password", false);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void handleOpenRegister(ActionEvent event) {
        try {
            BioskopApp.setRoot("register", "Register", false);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void onKeyPressEvent(KeyEvent keyEvent) {
        if(keyEvent.getCode() == KeyCode.ENTER ) {
            handleLogin();
        }
    }
}