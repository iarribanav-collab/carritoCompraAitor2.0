package edu.masanz.da.cw.model;

import java.io.Serializable;
import java.util.*;

public class Carrito implements Serializable {

    private Map<Integer, ItemCarrito> items = new HashMap<>();

    public void agregarProducto(Producto producto) {
        if (items.containsKey(producto.getId())) {
            items.get(producto.getId()).incrementarCantidad();
        } else {
            items.put(producto.getId(), new ItemCarrito(producto));
        }
    }

    public Collection<ItemCarrito> getItems() {
        return items.values();
    }

    public double getTotal() {
        return items.values()
                .stream()
                .mapToDouble(ItemCarrito::getSubtotal)
                .sum();
    }

    public boolean estaVacio() {
        return items.isEmpty();
    }

    public void vaciar() {
        items.clear();
    }

    public void incrementarProducto(int productoId) {
        ItemCarrito item = items.get(productoId);
        if (item != null) {
            item.incrementarCantidad();
        }
    }

    public void disminuirProducto(int productoId) {
        ItemCarrito item = items.get(productoId);
        if (item != null) {
            item.disminuirCantidad();
            if (item.getCantidad() <= 0) {
                items.remove(productoId);
            }
        }
    }

    public void eliminarProducto(int productoId) {
        items.remove(productoId);
    }

}
