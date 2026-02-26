package edu.masanz.da.cw.dao;

import edu.masanz.da.cw.model.Usuario;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
class UsuarioDaoDbTest {

    @Test
    void autenticar() {
        UsuarioDaoDb usuarioDaoDb = new UsuarioDaoDb();
        Usuario usuario = usuarioDaoDb.autenticar("admin","admin");
        assertNotNull(usuario);
        Usuario usuario2 = usuarioDaoDb.autenticar("Aitor","xxxx");
        assertNull(usuario2);
    }

}