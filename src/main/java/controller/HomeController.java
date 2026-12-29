package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HomeController {

    @FXML
    void btnCostomerDetailsOnAction(ActionEvent actionEvent) throws IOException {
        Stage stage = new Stage();
        stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/CustomerView.fxml"))));
        stage.setTitle("Customer Details");
        stage.show();
    }

    @FXML
    void btnItemDetailsOnAction(ActionEvent event) {
        System.out.println("hello");
    }

    @FXML
    void btnOrdersOnAction(ActionEvent event) {
        System.out.println("hello");
    }

}
