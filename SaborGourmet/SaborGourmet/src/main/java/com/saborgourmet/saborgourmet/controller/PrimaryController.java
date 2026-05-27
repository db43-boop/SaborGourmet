package com.saborgourmet.saborgourmet.controller;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import com.saborgourmet.saborgourmet.Producto;
import com.saborgourmet.saborgourmet.ProductoDAO;

public class PrimaryController {

    // Estas variables deben coincidir con los fx:id que pusiste en Scene Builder
    @FXML private TextField txtNombre;
    @FXML private TextField txtCategoria;
    @FXML private TextField txtStockActual;
    @FXML private TextField txtStockMinimo;
    @FXML private TextField txtPrecio;
    @FXML private Button btnGuardar;

    // Este método se ejecutará cuando presiones el botón GUARDAR
   @FXML
private void handleGuardar() {
    try {
        // 1. Obtener los datos de los TextField
        String nombre = txtNombre.getText();
        String categoria = txtCategoria.getText();
        int stockActual = Integer.parseInt(txtStockActual.getText());
        int stockMinimo = Integer.parseInt(txtStockMinimo.getText());
        double precio = Double.parseDouble(txtPrecio.getText());

        // 2. Crear el objeto Producto (usando tu clase Producto.java)
        Producto nuevoProducto = new Producto(nombre, categoria, stockActual, stockMinimo, precio);

        // 3. Llamar al DAO para guardar en SQL
        ProductoDAO dao = new ProductoDAO();
        dao.registrarProducto(nuevoProducto);

        // 4. Limpiar campos para el siguiente registro
        txtNombre.clear();
        txtCategoria.clear();
        txtStockActual.clear();
        txtStockMinimo.clear();
        txtPrecio.clear();

    } catch (NumberFormatException e) {
        System.err.println("Error: Asegúrate de que los números sean válidos.");
    }
}
}