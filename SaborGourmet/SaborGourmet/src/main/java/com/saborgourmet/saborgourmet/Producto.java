package com.saborgourmet.saborgourmet;

public class Producto {
    private String nombre;
    private String categoria;
    private int stockActual;
    private int stockMinimo;
    private double precio;

    public Producto(String nombre, String categoria, int stockActual, int stockMinimo, double precio) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.stockActual = stockActual;
        this.stockMinimo = stockMinimo;
        this.precio = precio;
    }

    public String getNombre() { return nombre; }
    public String getCategoria() { return categoria; }
    public int getStockActual() { return stockActual; }
    public int getStockMinimo() { return stockMinimo; }
    public double getPrecio() { return precio; }
}