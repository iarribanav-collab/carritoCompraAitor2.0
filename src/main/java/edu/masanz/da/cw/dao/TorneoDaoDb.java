package edu.masanz.da.cw.dao;

import edu.masanz.da.cw.bd.ConnectionManager;
import edu.masanz.da.cw.model.Torneo;
import edu.masanz.da.cw.model.Usuario;

import java.util.ArrayList;
import java.util.List;

public class TorneoDaoDb {

    public TorneoDaoDb() {
        ConnectionManager.conectar("carrito_db", "proy", "password");
    }

    public Torneo getTorneoById(int idTorneo) {
        Torneo torneo = null;
        String sql = "select nombre, descripcion, estado " +
                "from torneo " +
                "where id = ?";

        Object[] params = {idTorneo};
        Object[][] resultado = ConnectionManager.ejecutarSelectSQL(sql, params);

        if (resultado != null && resultado.length == 1) {
            torneo = new Torneo();
            String nombre = (String) resultado[0][0];
            String descripcion = (String) resultado[0][1];
            int estado = (int) resultado[0][2];
            torneo = new Torneo(idTorneo, nombre, descripcion, estado);
        }

        return torneo;
    }

    public List<Torneo> getAllTorneos(int estado) {
        List<Torneo> list = new ArrayList<>();
        String sql = "select id, nombre, descripcion, estado " +
                "from torneo where estado = ?";

        Object[] params = {estado};
        Object[][] resultado = ConnectionManager.ejecutarSelectSQL(sql, params);

        if (resultado != null && resultado.length == 1) {
            for (int i = 0; i < resultado.length; i++) {
                int id = (int) resultado[i][0];
                String nombre = (String) resultado[i][1];
                String descripcion = (String) resultado[i][2];
                estado = (int) resultado[i][3];
                Torneo torneo = new Torneo(id, nombre, descripcion, estado);
                list.add(torneo);
            }
        }
        
        return null;
    }

    public List<Torneo> getAllTorneos() {
       List<Torneo> list = new ArrayList<>();
        String sql = "select id, nombre, descripcion, estado " +
                "from torneo";

        Object[] params = {};
        Object[][] resultado = ConnectionManager.ejecutarSelectSQL(sql, params);

        if (resultado != null && resultado.length == 1) {
            for (int i = 0; i < resultado.length; i++) {
                int id = (int) resultado[i][0];
                String nombre = (String) resultado[i][1];
                String descripcion = (String) resultado[i][2];
                int estado = (int) resultado[i][3];
                Torneo torneo = new Torneo(id, nombre, descripcion, estado);
                list.add(torneo);
            }
        }

        return list;
    }

}
