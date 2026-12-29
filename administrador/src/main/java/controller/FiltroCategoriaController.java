/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;



import java.util.List;
import modelo.MaterialBibliografico;
import modelo.MaterialBibliograficoDao;
import vistas.PanelLibros;



public class FiltroCategoriaController {
 
    MaterialBibliograficoDao dao;
    private PanelLibros libros;
 
    public FiltroCategoriaController(PanelLibros libros) {
        this.libros = libros;
        this.dao = new MaterialBibliograficoDao();
    }
 
    public void cargarLibros() {
        List<MaterialBibliografico> lista = dao.listar();
        libros.mostrarLibros(lista);
    }
 

   public void filtrarCategoria(String categoriaId) {
        List<MaterialBibliografico> lista = dao.filtroCategoria(categoriaId);
        libros.mostrarLibros(lista);
    }
}
 
