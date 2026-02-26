package edu.masanz.da.cw.dao;

import edu.masanz.da.cw.bd.ConnectionManager;
import edu.masanz.da.cw.model.Usuario;

public class UsuarioDaoDb {

    public UsuarioDaoDb() {
        ConnectionManager.conectar("carrito_db","proy","password");
    }

    public  Usuario autenticar (String username, String password) {
        Usuario usuario = null;
        String sql = "select rol " +
                     "from usuario " +
                     "where username=? and password=?";

        Object[] params = {username, password};
        Object[][] resultado = ConnectionManager.ejecutarSelectSQL(sql, params);

        if (resultado != null && resultado.length == 1) {
            usuario = new Usuario();
            usuario.setUsername(username);
            usuario.setPassword(password);
            int rol = (int) resultado[0][0];
            usuario.setRol(rol);
        }

        return usuario;
    }

}
