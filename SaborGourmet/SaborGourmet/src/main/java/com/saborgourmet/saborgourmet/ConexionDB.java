package com.saborgourmet.saborgourmet;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {
    // CAMBIA 'nombre_de_tu_base_de_datos' por el nombre real de tu base de datos en MySQL
   private static final String URL = "jdbc:mysql://localhost:3306/saborgourmet_db";
    private static final String USUARIO = "root";
    private static final String PASSWORD = ""; 

    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, PASSWORD);
    }
}
