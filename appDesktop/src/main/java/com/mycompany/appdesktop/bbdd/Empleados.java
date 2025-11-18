/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.appdesktop.bbdd;

/**
 *
 * @author MEDAC
 */
public class Empleados {
    private int id;           // ID del empleado
    private String email;     // Correo electrónico
    private String nombre;    // Nombre del empleado
    private String rol;       // Rol del empleado
    private String acciones;  // Acciones asociadas
    private String estado;  // Acciones asociadas

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    // Constructor sin ID (para nuevos registros, el ID lo genera la BD)
    public Empleados(String email, String nombre, String rol, String acciones, String wEstado) {
        this.email = email;
        this.nombre = nombre;
        this.rol = rol;
        this.acciones = acciones;
        this.estado=wEstado;
    }

    // Constructor con ID (para registros existentes en la BD)
    public Empleados(int id, String email, String nombre, String rol, String acciones) {
        this.id = id;
        this.email = email;
        this.nombre = nombre;
        this.rol = rol;
        this.acciones = acciones;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }

    public String getAcciones() { return acciones; }
    public void setAcciones(String acciones) { this.acciones = acciones; }

    @Override
    public String toString() {
        return "Empleado{" +
                "id=" + id +
                ", email='" + email + '\'' +
                ", nombre='" + nombre + '\'' +
                ", rol='" + rol + '\'' +
                ", acciones='" + acciones + '\'' +
                '}';
    }
    /*
    CREATE TABLE `empleados` (
  `id` int NOT NULL AUTO_INCREMENT,
  `email` varchar(255) NOT NULL,
  `nombre` varchar(255) NOT NULL,
  `rol` varchar(100) DEFAULT NULL,
  `acciones` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

    CREATE TABLE `usuarios` (
  `nombre` varchar(50) NOT NULL,
  `apellido` varchar(50) NOT NULL,
  `dni` varchar(10) NOT NULL,
  `usuario` varchar(50) NOT NULL,
  `passwords` varchar(15) NOT NULL,
  `estado` char(1) NOT NULL,
  `fecha_creacion` datetime DEFAULT NULL,
  `fecha_actualizacion` datetime DEFAULT NULL,
  PRIMARY KEY (`usuario`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

    
    */
    
}
