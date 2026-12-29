/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author yugen
 */
public class MaterialBibliografico {

    private int material_bibliografico_id;
    private int material_dewey_id;
    private int anioPublicacion;
    private int categoria_id;
    private int tipo_material;

    private String dewey;
    private String imagen_url;
    private String isbn;
    private String titulo;
    private String autor;
    private String editorial;
    private String categoria;
    private String area_tematica;
    private String ubicacion_fisica;
    private String estado_fisico;
    private String fecha_registro;

    public MaterialBibliografico(int material_bibliografico_id, String isbn, String titulo, String autor,
            String editorial, String categoria, String area_tematica, String ubicacion_fisica,
            String estado_fisico, String fecha_registro, int tipo_material,
            int material_dewey_id, String imagen_url, int anioPublicacion,
            int categoria_id, String dewey) {
        this.material_bibliografico_id = material_bibliografico_id;
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.editorial = editorial;
        this.categoria = categoria;
        this.area_tematica = area_tematica;
        this.ubicacion_fisica = ubicacion_fisica;
        this.estado_fisico = estado_fisico;
        this.fecha_registro = fecha_registro;
        this.tipo_material = tipo_material;
        this.material_dewey_id = material_dewey_id;
        this.imagen_url = imagen_url;
        this.anioPublicacion = anioPublicacion;
        this.categoria_id = categoria_id;
        this.dewey = dewey;
    }

    public MaterialBibliografico() {
    }

    public void setMaterial_bibliografico_id(int material_bibliografico_id) {
        this.material_bibliografico_id = material_bibliografico_id;
    }

    public int getMaterial_bibliografico_id() {
        return this.material_bibliografico_id;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getIsbn() {
        return this.isbn;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getTitulo() {
        return this.titulo;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getAutor() {
        return this.autor;
    }

    public void setEditorial(String editorial) {
        this.editorial = editorial;
    }

    public String getEditorial() {
        return this.editorial;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getCategoria() {
        return this.categoria;
    }

    public void setArea_tematica(String area_tematica) {
        this.area_tematica = area_tematica;
    }

    public String getArea_tematica() {
        return this.area_tematica;
    }

    public void setUbicacion_fisica(String ubicacion_fisica) {
        this.ubicacion_fisica = ubicacion_fisica;
    }

    public String getUbicacion_fisica() {
        return this.ubicacion_fisica;
    }

    public void setEstado_fisico(String estado_fisico) {
        this.estado_fisico = estado_fisico;
    }

    public String getEstado_fisico() {
        return this.estado_fisico;
    }

    public void setFecha_registro(String fecha_registro) {
        this.fecha_registro = fecha_registro;
    }

    public String getFecha_registro() {
        return this.fecha_registro;
    }

    public void setTipo_material(int tipo_material) {
        this.tipo_material = tipo_material;
    }

    public int getTipo_material() {
        return this.tipo_material;
    }

    public void setMaterial_dewey_id(int material_dewey_id) {
        this.material_dewey_id = material_dewey_id;
    }

    public int getMaterial_dewey_id() {
        return this.material_dewey_id;
    }

    public void setImagen_url(String imagen_url) {
        this.imagen_url = imagen_url;
    }

    public String getImagen_url() {
        return this.imagen_url;
    }

    public void setAnioPublicacion(int anioPublicacion) {
        this.anioPublicacion = anioPublicacion;
    }

    public int getAnioPublicacion() {
        return this.anioPublicacion;
    }

    public void setCategoria_id(int categoria_id) {
        this.categoria_id = categoria_id;
    }

    public int getCategoria_id() {
        return this.categoria_id;
    }

    public void setDewey(String dewey) {
        this.dewey = dewey;
    }

    public String getDewey() {
        return this.dewey;
    }

    @Override
    public String toString() {
        return material_bibliografico_id + " | "
                + titulo + " | "
                + autor + " | "
                + editorial + " | "
                + estado_fisico;
    }
}
