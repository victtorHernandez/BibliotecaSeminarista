



package controller;

import java.util.List;
import modelo.Categoria;
import modelo.CategoriaDao;
import vistas.PanelNavbar;

public class CategoriasController {

    private CategoriaDao dao;
    private PanelNavbar vista;

    public CategoriasController(PanelNavbar vista) {
        this.vista = vista;
        this.dao = new CategoriaDao();
    }

    public void cargarCategorias() {

        List<Categoria> listaCategorias = dao.listar();

        vista.mostrarCategorias(listaCategorias);
    }
}