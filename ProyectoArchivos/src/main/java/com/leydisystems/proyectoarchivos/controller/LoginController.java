package com.leydisystems.proyectoarchivos.controller;

import com.leydisystems.proyectoarchivos.MainApplication;
import com.leydisystems.proyectoarchivos.clases.User;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class LoginController {

    //Message label
    @FXML
    private Label lblMessage;
    //User object
    User user = new User("Admin", "1234");

    //Password Field
    @FXML
    private TextField tfPassword;

    //UserName Field
    @FXML
    private TextField tfUserName;

    @FXML
    void OnLogin(ActionEvent event) {
        // Get username
        String username =
                tfUserName.getText();

        // Get password
        String password =
                tfPassword.getText();

        // Validate login
        if(user.validateLogin(
                username,
                password
        )) {

            try {

                FXMLLoader loader = new FXMLLoader(MainApplication.class.getResource("inventory-view.fxml"));

                Scene scene = new Scene(loader.load());

                Stage stage = new Stage();

                stage.setTitle("Hardware Store");

                stage.setScene(scene);

                stage.show();

                // Close login window
                Stage loginWindow = (Stage) tfUserName.getScene().getWindow();

                loginWindow.close();

            } catch (Exception e) {

                lblMessage.setText(
                        "Window error"
                );
            }

        } else {

            lblMessage.setText(
                    "Incorrect username or password"
            );
        }

    }

}
