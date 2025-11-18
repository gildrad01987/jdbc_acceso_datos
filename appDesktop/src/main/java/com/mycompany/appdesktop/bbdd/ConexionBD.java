/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.appdesktop.bbdd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    
    private static Connection conexion = null;
    private static final String URL = "jdbc:mysql://151.245.0.73/interfaces"; // Reemplazar
    private static final String USUARIO = "usuario"; // Reemplazar
    private static final String CONTRASENA = "1234"; // Reemplazar

    
    

    public static Connection getConexion() {
        try {
            // Cargar el controlador (opcional en versiones recientes, pero seguro)
            // Class.forName("com.mysql.cj.jdbc.Driver"); 
            
            // Establecer la conexión
            conexion = DriverManager.getConnection(URL, USUARIO, CONTRASENA);
            System.out.println("Conexión establecida con éxito.");
        } catch (SQLException e) {
            System.out.println("Error al establecer la conexión: " + e.getMessage());
        }
        return conexion;
    }

    public static void cerrarConexion() {
        if (conexion != null) {
            try {
                conexion.close();
                System.out.println("Conexión cerrada.");
            } catch (SQLException e) {
                System.out.println("Error al cerrar la conexión: " + e.getMessage());
            }
        }
    }
}
