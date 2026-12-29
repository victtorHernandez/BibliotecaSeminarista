/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bibliotecarioInventario.model;

/**
 *
 * @author USUARIO
 */
public class Agregar {
    private String titulo;
    private String autor;
    private String editorial;
    private String añoPublicacion;
    private String numeroEjemplares;
    private String codigoDewey;
    private String isbn;
    private String categoria;
    private String imagenUrl;
    private String areaTematica;
    private String ubicacionFisica;
    

    public Agregar(String titulo, String autor, String editorial, String añoPublicacion, String numeroEjemplares, String codigoDewey, String isbn, String categoria, String imagenUrl, String areaTematica,String ubicacionFisica) {
        this.titulo = titulo;
        this.autor = autor;
        this.editorial = editorial;
        this.añoPublicacion = añoPublicacion;
        this.numeroEjemplares = numeroEjemplares;
        this.codigoDewey = codigoDewey;
        this.isbn = isbn;
        this.categoria = categoria;
        this.imagenUrl = imagenUrl;
        this.areaTematica = areaTematica;
        this.ubicacionFisica = ubicacionFisica;
        
    }
    public Agregar() {
    }

   

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getEditorial() {
        return editorial;
    }

    public void setEditorial(String editorial) {
        this.editorial = editorial;
    }

    public String getAñoPublicacion() {
        return añoPublicacion;
    }

    public void setAñoPublicacion(String añoPublicacion) {
        this.añoPublicacion = añoPublicacion;
    }

    public String getNumeroEjemplares() {
        return numeroEjemplares;
    }

    public void setNumeroEjemplares(String numeroEjemplares) {
        this.numeroEjemplares = numeroEjemplares;
    }

    public String getCodigoDewey() {
        return codigoDewey;
    }

    public void setCodigoDewey(String codigoDewey) {
        this.codigoDewey = codigoDewey;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getImagenUrl() {
        return imagenUrl;
    }

    public void setImagenUrl(String imagenUrl) {
        this.imagenUrl = imagenUrl;
    }

    public String getAreaTematica() {
        return areaTematica;
    }

    public void setAreaTematica(String areaTematica) {
        this.areaTematica = areaTematica;
    }

    public String getUbicacionFisica() {
        return ubicacionFisica;
    }

    public void setUbicacionFisica(String ubicacionFisica) {
        this.ubicacionFisica = ubicacionFisica;
    }
    
    
    
    
}


