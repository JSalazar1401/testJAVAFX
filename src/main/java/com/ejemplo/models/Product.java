package com.ejemplo.models;

public class Product {
    private int id;
    private String nombre;
    private double precio;
    private int cantidad;

    //Constructor para los datos de la DB
    public Product(int id, String nombre, double precio, int cantidad){
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    //Constructor para lo que yo pueda crear
    public Product(String nombre, double precio, int cantidad){
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public int getId(){
        return  this.id;
    }

    public void setId(int id){
        this.id = id;
    }

    public String getNombre(){
        return  this.nombre;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public double getPrecio(){
        return  this.precio;
    }

    public void setPrecio(double precio){
        this.precio = precio;
    }

    public int getCantidad(){
        return  this.cantidad;
    }

    public void setCantidad(int cantidad){
        this.cantidad = cantidad;
    }
}
