package com.feria.modelos;


public class Producto {
    // Umbral centralizado para evitar repetir el número mágico 5
    private static final int UMBRAL_STOCK_BAJO = 5;
    public String nombre;
    public double precio;
    public int stock;
    public String categoriaProducto;  // duplicado con la categoría del emprendedor
    public String emprendedorId;      // referencia inconsistente

    public Producto(String nombre, double precio, int stock, String categoriaProd, String empId) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.categoriaProducto = categoriaProd;
        this.emprendedorId = empId;
    }


    public double valorTotal() {
        return precio * stock;
    }


    public String mostrar() {
        return nombre + " - $" + precio + " (stock: " + stock + ")";
    }


    public boolean hayStockBajo() {
        return stock < UMBRAL_STOCK_BAJO;
    }


    //Helper explícito para consultar disponibilidad de stock sin repetir comparaciones
    public boolean tieneStockSuficiente(int cantidad) {
      return this.stock >= cantidad;
    }
}