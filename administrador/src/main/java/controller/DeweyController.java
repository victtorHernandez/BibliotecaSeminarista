package controller;

import java.util.List;
import modelo.Dewey;
import modelo.DeweyDao;
import vistas.PanelNavbar;

public class DeweyController {

    private DeweyDao dao;
    private PanelNavbar vista;

    public DeweyController(PanelNavbar vista) {
        this.vista = vista;
        this.dao = new DeweyDao();
    }

    public void cargarDewey() {

        List<Dewey> lista = dao.listar();

        vista.mostrarDewey(lista);
    }
}