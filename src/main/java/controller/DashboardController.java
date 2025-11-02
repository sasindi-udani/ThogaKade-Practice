package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;

public class DashboardController {
    public AnchorPane root;

    public void btnCustomerOnAction(ActionEvent actionEvent) throws IOException {
        Parent load = FXMLLoader.load(getClass().getResource("../view/customer_form.fxml"));
        assert root != null;

        root.getChildren().clear();
        root.getChildren().add(load);

    }

    public void btnItemOnAction(ActionEvent actionEvent) throws IOException {
        Parent load = FXMLLoader.load(getClass().getResource("../view/item_form.fxml"));
        assert root != null;

        root.getChildren().clear();
        root.getChildren().add(load);
    }

    public void btnOrderOnAction(ActionEvent actionEvent) throws IOException {
        Parent load = FXMLLoader.load(getClass().getResource("../view/order_form.fxml"));
        assert root != null;

        root.getChildren().clear();
        root.getChildren().add(load);

    }

    public void btnAboutOnAction(ActionEvent actionEvent) throws IOException {
        Parent load = FXMLLoader.load(getClass().getResource("../view/about.fxml"));
        assert root != null;

        root.getChildren().clear();
        root.getChildren().add(load);
    }

    public void btnDashboardOnAction(ActionEvent actionEvent) throws IOException {
        Parent load = FXMLLoader.load(getClass().getResource("../view/dashboard.fxml"));
        assert root != null;

        root.getChildren().clear();
        root.getChildren().add(load);
    }
}
