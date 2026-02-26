package edu.masanz.da.cw.service;

import edu.masanz.da.cw.model.Producto;
import java.util.*;

public class ProductoService {

    private Map<Integer, Producto> productos = Map.of(
            1, new Producto(1, "Portátil", 1200),
            2, new Producto(2, "Ratón", 25),
            3, new Producto(3, "Teclado", 50)
    );

    public Collection<Producto> listarProductos() {
        return productos.values();
    }

    public Producto obtenerPorId(int id) {
        return productos.get(id);
    }

}