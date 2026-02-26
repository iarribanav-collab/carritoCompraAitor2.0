package edu.masanz.da.cw.service;

import edu.masanz.da.cw.dao.UsuarioDaoDb;
import edu.masanz.da.cw.model.Usuario;

import java.util.Map;

public class UsuarioService {

    private UsuarioDaoDb dao = new UsuarioDaoDb();

    public Usuario autenticar(String username, String password) {
        return dao.autenticar(username, password);
    }

}