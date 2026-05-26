package com.leydisystems.proyectoarchivos.controller;

import com.leydisystems.proyectoarchivos.clases.Product;
import com.leydisystems.proyectoarchivos.utilidades.FileService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class InventoryController {

    // ComboBox
    @FXML
    private ComboBox<String> comboProductType;

    // TextFields
    @FXML
    private TextField tfProductName;

    @FXML
    private TextField tfProductPrice;

    @FXML
    private TextField tfProductQuantity;

    // Labels
    @FXML
    private Label lblTotalPrice;

    @FXML
    private Label lblFinalTotal;

    // TableView
    @FXML
    private TableView<Product> tableProducts;

    // Columns
    @FXML
    private TableColumn<Product, String> typeColumn;

    @FXML
    private TableColumn<Product, String> nameColumn;

    @FXML
    private TableColumn<Product, Double> priceColumn;

    @FXML
    private TableColumn<Product, Integer> quantityColumn;

    @FXML
    private TableColumn<Product, Double> totalColumn;

    // Final total
    private double finalTotal = 0;

    // Initialize method
    @FXML
    public void initialize() {

        // ComboBox items
        comboProductType.getItems().addAll(

                "Martillo",
                "Clavos",
                "Taladro",
                "Pintura",
                "Sierra",
                "Cemento",
                "Tornillos",
                "Pinzas",
                "Llave Inglesa"
        );

        // Table columns
        typeColumn.setCellValueFactory(
                new PropertyValueFactory<>(
                        "productType"
                )
        );

        nameColumn.setCellValueFactory(
                new PropertyValueFactory<>(
                        "productName"
                )
        );

        priceColumn.setCellValueFactory(
                new PropertyValueFactory<>(
                        "productPrice"
                )
        );

        quantityColumn.setCellValueFactory(
                new PropertyValueFactory<>(
                        "productQuantity"
                )
        );

        totalColumn.setCellValueFactory(
                new PropertyValueFactory<>(
                        "total"
                )
        );
    }

    // Save product
    @FXML
    public void saveProduct() {

        try {

            // Get data
            String productType =
                    comboProductType.getValue();

            String productName =
                    tfProductName.getText();

            double productPrice =
                    Double.parseDouble(
                            tfProductPrice.getText()
                    );

            int productQuantity =
                    Integer.parseInt(
                            tfProductQuantity.getText()
                    );

            // Create product object
            Product product =
                    new Product(
                            productType,
                            productName,
                            productPrice,
                            productQuantity
                    );

            // Add to table
            tableProducts.getItems().add(product);

            // Save in txt file
            FileService.saveProduct(
                    product.saveFileFormat()
            );

            // Product total
            double productTotal =
                    product.getTotal();

            // Show product total
            lblTotalPrice.setText(
                    "$" + productTotal
            );

            // Final total
            finalTotal += productTotal;

            // Show final total
            lblFinalTotal.setText(
                    "$" + finalTotal
            );

            // Clear fields
            clearFields();

        } catch (Exception e) {

            System.out.println(
                    "Incorrect data"
            );
        }
    }

    // Clear fields
    public void clearFields() {

        comboProductType.setValue(null);

        tfProductName.clear();

        tfProductPrice.clear();

        tfProductQuantity.clear();
    }

    // Clear button
    @FXML
    public void clearFieldsButton() {

        clearFields();

        tableProducts.getItems().clear();

        lblTotalPrice.setText("$0");

        lblFinalTotal.setText("$0");

        finalTotal = 0;
    }
}
