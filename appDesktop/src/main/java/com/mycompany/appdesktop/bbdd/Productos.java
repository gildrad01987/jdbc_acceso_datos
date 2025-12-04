/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.appdesktop.bbdd;

/**
 *
 * @author MEDAC
 */
public class Productos {
    
    private String nombre;
    private String categoria;
    private int stock;
    private double precio;
    private String estado;
    private String acciones;
    

    public Productos() {
    }

    public Productos(String nombre, String categoria, int stock, double precio, String estado, String acciones) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.stock = stock;
        this.precio = precio;
        this.estado = estado;
        this.acciones = acciones;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getAcciones() {
        return acciones;
    }

    public void setAcciones(String acciones) {
        this.acciones = acciones;
    }

    @Override
    public String toString() {
        return "Productos{" + "nombre=" + nombre + ", categoria=" + categoria + ", stock=" + stock + ", precio=" + precio + ", estado=" + estado + ", acciones=" + acciones + '}';
    }
    
    
    
}
