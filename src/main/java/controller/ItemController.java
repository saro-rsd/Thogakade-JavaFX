package controller;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import model.ItemModel;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ItemController {

    @FXML
    private TableColumn colItemCode;

    @FXML
    private TableColumn colItemDes;

    @FXML
    private TableColumn colPackSize;

    @FXML
    private TableColumn colQty;

    @FXML
    private TableColumn colUnitPrice;

    @FXML
    private TableView tblView;

    @FXML
    void btnAddOnAction(ActionEvent event) {

    }

    @FXML
    void btnBackOnAction(ActionEvent event) throws IOException {
        Stage currentStage =(Stage)((Node) event.getSource()).getScene().getWindow();
        Stage stage = new Stage();
        stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/HomeView.fxml"))));
        stage.setTitle("Home Page");
        stage.show();
        currentStage.hide();
    }

    @FXML
    void btnReloadOnAction(ActionEvent event) {
        loadItem();
    }

    @FXML
    void initialize() {
        colItemCode.setCellValueFactory(new PropertyValueFactory<>("ItemCode"));
        colItemDes.setCellValueFactory(new PropertyValueFactory<>("Description"));
        colPackSize.setCellValueFactory(new PropertyValueFactory<>("PackSize"));
        colUnitPrice.setCellValueFactory(new PropertyValueFactory<>("UnitPrice"));
        colQty.setCellValueFactory(new PropertyValueFactory<>("QtyOnHand"));

        loadItem();
    }

    void loadItem() {
        try {
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/thogakade", "root", "12345");
            ResultSet resultSet = connection.createStatement().executeQuery("select * from item");
            ArrayList<ItemModel> ItemList = new ArrayList<>();

            while (resultSet.next()) {
                ItemList.add(
                        new ItemModel(
                                resultSet.getString(1),
                                resultSet.getString(2),
                                resultSet.getString(3),
                                resultSet.getDouble(4),
                                resultSet.getInt(5)
                        )
                );
            }
            tblView.setItems(FXCollections.observableArrayList(ItemList));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
