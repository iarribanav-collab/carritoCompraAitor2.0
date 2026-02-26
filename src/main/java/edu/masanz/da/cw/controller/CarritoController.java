package edu.masanz.da.cw.controller;

import edu.masanz.da.cw.model.*;
import edu.masanz.da.cw.service.ProductoService;

import java.util.Map;

import io.javalin.http.Context;

public class CarritoController {

    private static ProductoService productoService = new ProductoService();

    public static void listarProductos(Context ctx) {
        String username = obtenerUsername(ctx);
        ctx.render("/templates/productos.ftl",
                Map.of(
                        "username", username,
                        "productos", productoService.listarProductos()
                        )
        );
    }

    public static void agregarProducto(Context ctx) {
        int id = Integer.parseInt(ctx.pathParam("id"));
        Producto producto = productoService.obtenerPorId(id);

        Carrito carrito = obtenerCarrito(ctx);
        carrito.agregarProducto(producto);

        ctx.sessionAttribute("carrito", carrito);
        ctx.redirect("/cart");
    }

    public static void verCarrito(Context ctx) {
        Carrito carrito = obtenerCarrito(ctx);
        String username = obtenerUsername(ctx);

        ctx.render("/templates/carrito.ftl",
                Map.of(
                        "username", username,
                        "items", carrito.getItems(),
                        "total", carrito.getTotal(),
                        "vacio", carrito.estaVacio()
                )
        );
    }

    public static void incrementarProducto(Context ctx) {
        int id = Integer.parseInt(ctx.pathParam("id"));
        Carrito carrito = obtenerCarrito(ctx);
        carrito.incrementarProducto(id);
        ctx.redirect("/cart");
    }

    public static void disminuirProducto(Context ctx) {
        int id = Integer.parseInt(ctx.pathParam("id"));
        Carrito carrito = obtenerCarrito(ctx);
        carrito.disminuirProducto(id);
        ctx.redirect("/cart");
    }

    public static void eliminarProducto(Context ctx) {
        int id = Integer.parseInt(ctx.pathParam("id"));
        Carrito carrito = obtenerCarrito(ctx);
        carrito.eliminarProducto(id);
        ctx.redirect("/cart");
    }

    public static void vaciarCarrito(Context ctx) {
        Carrito carrito = obtenerCarrito(ctx);
        carrito.vaciar();
        ctx.redirect("/cart");
    }

    public static Carrito obtenerCarrito(Context ctx) {
        Carrito carrito = ctx.sessionAttribute("carrito");

        if (carrito == null) {
            carrito = new Carrito();
        }

        return carrito;
    }

    public static String obtenerUsername(Context ctx) {
        String username = ctx.sessionAttribute("username");
        return username != null ? username : "";
    }

}
