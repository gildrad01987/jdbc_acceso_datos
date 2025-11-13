/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.appdesktop;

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

    // Constructor sin ID (para nuevos registros, el ID lo genera la BD)
    public Empleados(String email, String nombre, String rol, String acciones) {
        this.email = email;
        this.nombre = nombre;
        this.rol = rol;
        this.acciones = acciones;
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
    
    
}
