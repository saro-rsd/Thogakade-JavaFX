package controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import model.CustomerModel;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class CustomerController {

    @FXML
    private TableColumn colCustAddress;

    @FXML
    private TableColumn colCustCity;

    @FXML
    private TableColumn colCustDob;

    @FXML
    private TableColumn colCustId;

    @FXML
    private TableColumn colCustName;

    @FXML
    private TableColumn colCustPostalCode;

    @FXML
    private TableColumn colCustProvince;

    @FXML
    private TableColumn colCustSalary;

    @FXML
    private TableColumn colCustTitle;

    @FXML
    private TableView tblView;

    @FXML
    void initialize() {
        colCustId.setCellValueFactory(new PropertyValueFactory<>("CustID"));
        colCustTitle.setCellValueFactory(new PropertyValueFactory<>("CustTitle"));
        colCustName.setCellValueFactory(new PropertyValueFactory<>("CustName"));
        colCustDob.setCellValueFactory(new PropertyValueFactory<>("DOB"));
        colCustSalary.setCellValueFactory(new PropertyValueFactory<>("salary"));
        colCustAddress.setCellValueFactory(new PropertyValueFactory<>("CustAddress"));
        colCustCity.setCellValueFactory(new PropertyValueFactory<>("City"));
        colCustProvince.setCellValueFactory(new PropertyValueFactory<>("Province"));
        colCustPostalCode.setCellValueFactory(new PropertyValueFactory<>("PostalCode"));

        loadCustomer();
    }

    void loadCustomer() {
        try {
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/thogakade", "root", "12345");
            ResultSet resultSet = connection.createStatement().executeQuery("select * from customer");
            ArrayList<CustomerModel> customerList = new ArrayList<>();

            while (resultSet.next()) {
                customerList.add(
                        new CustomerModel(
                                resultSet.getString(1),
                                resultSet.getString(2),
                                resultSet.getString(3),
                                resultSet.getDate(4),
                                resultSet.getDouble(5),
                                resultSet.getString(6),
                                resultSet.getString(7),
                                resultSet.getString(8),
                                resultSet.getInt(9)
                        )
                );
            }
            tblView.setItems(FXCollections.observableArrayList(customerList));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    void btnAddOnAction(ActionEvent event) {

    }

    @FXML
    void btnBackOnAction(ActionEvent event) {

    }

    @FXML
    void btnReloadOnAction(ActionEvent event) {
        loadCustomer();
    }

}
