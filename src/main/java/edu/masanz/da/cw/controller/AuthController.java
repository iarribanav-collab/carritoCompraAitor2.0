package edu.masanz.da.cw.controller;

import edu.masanz.da.cw.model.Usuario;
import edu.masanz.da.cw.service.UsuarioService;
import io.javalin.http.Context;

import java.util.Map;

public class AuthController {

    private static UsuarioService usuarioService = new UsuarioService();

    public static void login(Context ctx) {
        ctx.render("/templates/login.ftl");
    }

    public static void procesarLogin(Context ctx) {

        String username = ctx.formParam("username");
        String password = ctx.formParam("password");

        Usuario usuario = usuarioService.autenticar(username, password);

        if (usuario != null) {
            ctx.sessionAttribute("username", username);
            ctx.redirect("/");
        } else {
            ctx.render("/templates/login.ftl",
                    Map.of("error", "Credenciales inválidas"));
        }
    }

    public static void logout(Context ctx) {
//        ctx.req().getSession().invalidate();// invalidamos la sesión, eliminar todos los atributos
        ctx.req().getSession().removeAttribute("username");// eliminamos solo el atributo username
        ctx.redirect("/login");
    }

}
