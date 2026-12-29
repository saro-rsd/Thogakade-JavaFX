package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HomeController {

    @FXML
    void btnCostomerDetailsOnAction(ActionEvent actionEvent) throws IOException {
        Stage currentStage =(Stage)((Node) actionEvent.getSource()).getScene().getWindow();
        Stage stage = new Stage();
        stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/CustomerView.fxml"))));
        stage.setTitle("Customer Details");
        stage.show();
        currentStage.hide();
    }

    @FXML
    void btnItemDetailsOnAction(ActionEvent event) throws IOException{
        Stage currentStage =(Stage)((Node) event.getSource()).getScene().getWindow();
        Stage stage = new Stage();
        stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/ItemView.fxml"))));
        stage.setTitle("Item Details");
        stage.show();
        currentStage.hide();
    }

    @FXML
    void btnOrdersOnAction(ActionEvent event) {
        System.out.println("hello");
    }

}
