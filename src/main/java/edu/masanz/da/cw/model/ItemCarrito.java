package edu.masanz.da.cw.model;

import java.io.Serializable;

public class ItemCarrito implements Serializable {

    private Producto producto;
    private int cantidad;

    public ItemCarrito(Producto producto) {
        this.producto = producto;
        this.cantidad = 1;
    }

    public void incrementarCantidad() {
        this.cantidad++;
    }

    public void disminuirCantidad() {
        if (this.cantidad > 0) {
            this.cantidad--;
        }
    }

    public double getSubtotal() {
        return producto.getPrecio() * cantidad;
    }

    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }
}