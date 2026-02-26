package edu.masanz.da.cw.dao;

import edu.masanz.da.cw.model.Torneo;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
class TorneoDaoDbTest {

    @Test
    void getTorneoById() {
        TorneoDaoDb torneoDaoDb = new TorneoDaoDb();
        Torneo torneo = torneoDaoDb.getTorneoById(1);
        assertNotNull(torneo);
        torneo = torneoDaoDb.getTorneoById(1000);
        assertNull(torneo);
    }

    @Test
    void getAllTorneos() {
        TorneoDaoDb torneoDaoDb = new TorneoDaoDb();
        List<Torneo> torneos = torneoDaoDb.getAllTorneos();
        assert (torneos.size() == 3);
    }

    @Test
    void testGetAllTorneos() {
        TorneoDaoDb torneoDaoDb = new TorneoDaoDb();
        List<Torneo> torneos = torneoDaoDb.getAllTorneos(1);
        assert (torneos.size() == 2);
    }
}