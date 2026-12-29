package controller;

import java.util.List;
import modelo.MaterialBibliografico;
import modelo.MaterialBibliograficoDao;
import vistas.PanelLibros;

public class MaterialBibliograficoController {

    private final MaterialBibliograficoDao dao;
    private final PanelLibros vista;

    public MaterialBibliograficoController(PanelLibros vista) {
        this.vista = vista;
        this.dao = new MaterialBibliograficoDao();
    }

    public void mostrarLibros() {

        List<MaterialBibliografico> libros = dao.listar();
        vista.mostrarLibros(libros);
    }

    public void buscar(String texto) {

        List<MaterialBibliografico> libros =
            dao.buscarPorTitulo(texto);

        vista.mostrarLibros(libros);
    }
}