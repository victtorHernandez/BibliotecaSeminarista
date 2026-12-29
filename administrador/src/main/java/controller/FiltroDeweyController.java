package controller;

import java.util.List;
import modelo.MaterialBibliografico;
import modelo.MaterialBibliograficoDao;
import vistas.PanelLibros;

public class FiltroDeweyController {

    private MaterialBibliograficoDao dao;
    private PanelLibros vista;

    public FiltroDeweyController(PanelLibros vista) {
        this.vista = vista;
        this.dao = new MaterialBibliograficoDao();
    }

    public void cargarLibros() {
        List<MaterialBibliografico> lista = dao.listar();
        vista.mostrarLibros(lista);
    }

    public void filtrarDewey(String dewey) {
        List<MaterialBibliografico> lista = dao.filtroDewey(dewey);
        vista.mostrarLibros(lista);
    }
}