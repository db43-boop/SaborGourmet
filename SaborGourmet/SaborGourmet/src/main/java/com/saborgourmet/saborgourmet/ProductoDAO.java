package com.saborgourmet.saborgourmet;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ProductoDAO {
    public void registrarProducto(Producto p) {
        String sql = "INSERT INTO productos (nombre, categoria, stock_actual, stock_minimo, precio) VALUES (?,?,?,?,?)";
        
        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getCategoria());
            ps.setInt(3, p.getStockActual());
            ps.setInt(4, p.getStockMinimo());
            ps.setDouble(5, p.getPrecio());
            
            ps.executeUpdate();
            System.out.println("¡Producto guardado exitosamente en la base de datos!");
            
        } catch (SQLException e) {
            System.err.println("Error al guardar: " + e.getMessage());
        }
    }
}
