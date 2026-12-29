/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package reportes.model;

/**
 *
 * @author USUARIO
 */
public class Reportes {

    private int id;
    private String nombreReporte;
    private String fechaGeneracion;
    private String contenido;
    private int totalRegistros;

    public Reportes() {
    }

    public Reportes(int id, String nombreReporte, String fechaGeneracion, String contenido, int totalRegistros) {
        this.id = id;
        this.nombreReporte = nombreReporte;
        this.fechaGeneracion = fechaGeneracion;
        this.contenido = contenido;
        this.totalRegistros = totalRegistros;
    }

    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombreReporte() {
        return nombreReporte;
    }

    public void setNombreReporte(String nombreReporte) {
        this.nombreReporte = nombreReporte;
    }

    public String getFechaGeneracion() {
        return fechaGeneracion;
    }

    public void setFechaGeneracion(String fechaGeneracion) {
        this.fechaGeneracion = fechaGeneracion;
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public int getTotalRegistros() {
        return totalRegistros;
    }

    public void setTotalRegistros(int totalRegistros) {
        this.totalRegistros = totalRegistros;
    }
}
