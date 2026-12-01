package com.ejemplo.controllers;

import com.ejemplo.dao.ProductDAO;
import com.ejemplo.models.Product;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class ProductController {
    // Variables para manipular los TextField de la vista products_view.fxml
    @FXML
    private TextField txtProductName;
    @FXML
    private TextField txtPrice;
    @FXML
    private TextField txtQuantity;

    // Variable que maneja la tabla de productos
    @FXML
    private TableView<Product> productsTable;

    // Variables que controlan cada columna :)
    @FXML
    private TableColumn<Product, Integer> colId;
    @FXML
    private TableColumn<Product, String> colName;
    @FXML
    private TableColumn<Product, Double> colPrice;
    @FXML
    private TableColumn<Product, Integer> colQuantity;

    private final ProductDAO dao = new ProductDAO();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colPrice.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colQuantity.setCellValueFactory(new PropertyValueFactory<>("cantidad"));

        productsTable.getSelectionModel().selectedItemProperty().addListener((obs, last, selected) -> {
            if (selected != null) {
                txtProductName.setText(selected.getNombre());
                txtPrice.setText(String.valueOf(selected.getPrecio()));
                txtQuantity.setText(String.valueOf(selected.getCantidad()));
            }
        });

        // Cargar los datos desde la DB
        loadData();
    }

    private void loadData() {
        productsTable.setItems(FXCollections.observableArrayList(dao.getAllProducts()));
    }

    private void validateFields() {
        // Validar que los campos esten llenos y no cantidad negativas
        if (txtProductName.getText().isBlank() ||
                txtPrice.getText().isBlank() ||
                txtQuantity.getText().isBlank()) {
            throw new IllegalArgumentException("Es necesario llenar todos los campos :C");
        }
        double price = Double.parseDouble(txtPrice.getText());
        int quantity = Integer.parseInt(txtQuantity.getText());
        if (price < 0 || quantity < 0) {
            throw new IllegalArgumentException("No se puden guardar cantidades negativas");
        }
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Importante!!");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
    /* Agregar los decoradores del FX */
    @FXML
    private void createProduct() {
        try {
            validateFields();
            Product prd = new Product(
                    txtProductName.getText(),
                    Double.parseDouble(txtPrice.getText()),
                    Integer.parseInt(txtQuantity.getText()));
            if (dao.insertProduct(prd)) {
                showAlert("El producto se creo con exito");
                loadData();
                cleanFields();
            }
        } catch (Exception e) {
            showAlert(e.getMessage());
        }
    }
    @FXML
    private void updateProduct() {
        Product prd = productsTable.getSelectionModel().getSelectedItem();
        if (prd == null) {
            showAlert("Es necesario seleccionar un producto");
            return;
        }
        try {
            validateFields();
            Product selected = new Product(
                    prd.getId(),
                    txtProductName.getText(),
                    Double.parseDouble(txtPrice.getText()),
                    Integer.parseInt(txtQuantity.getText()));
            if (dao.updateProduct(selected)) {
                showAlert("El producto se actualizo con exito");
                loadData();
                cleanFields();
            }
        } catch (Exception e) {
            showAlert(e.getMessage());
        }
    }
    @FXML
    private void deleteProduct() {
        Product prd = productsTable.getSelectionModel().getSelectedItem();
        if (prd == null) {
            showAlert("Es necesario seleccionar un producto");
            return;
        }
        if (dao.deleteProduct(prd.getId())) {
            showAlert("El producto se elimino con exito");
            loadData();
            cleanFields();
        }
    }

    @FXML
    private void cleanFields(){
        txtProductName.clear();
        txtPrice.clear();
        txtQuantity.clear();
    }

}
