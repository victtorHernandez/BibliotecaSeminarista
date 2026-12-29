/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author yugen
 */
public class Prestamos {

    private int prestamo_id, material_id, usuario_id, bibliotecario_id;
    private String fecha_prestamo, fecha_devolucion_estimada, fecha_devolucion_real, estado;

    public Prestamos(int prestamo_id, int material_id, int bibliotecario_id,
            String fecha_prestamo, String fecha_devolucion_estimada,
            String fecha_devolucion_real, String estado) {
        this.prestamo_id = prestamo_id;
        this.material_id = material_id;
        this.bibliotecario_id = bibliotecario_id;
        this.fecha_prestamo = fecha_prestamo;
        this.fecha_devolucion_estimada = fecha_devolucion_estimada;
        this.fecha_devolucion_real = fecha_devolucion_real;
        this.estado = estado;
    }

    public Prestamos() {
    }

    public void setPrestamoId(int prestamo_id) {
        this.prestamo_id = prestamo_id;
    }

    public int getPrestamoId() {
        return this.prestamo_id;
    }

    public void setMaterial_id(int material_id) {
        this.material_id = material_id;
    }

    public int getMaterial_id() {
        return this.material_id;
    }

    public void setUsuario_id(int usuario_id) {
        this.usuario_id = usuario_id;
    }

    public int getUsuario_id() {
        return this.usuario_id;
    }

    public void setBibliotecario_id(int bibliotecario_id) {
        this.bibliotecario_id = bibliotecario_id;
    }

    public int getBibliotecario_id() {
        return this.bibliotecario_id;
    }

    public void setFecha_prestamo(String fecha_prestamo) {
        this.fecha_prestamo = fecha_prestamo;
    }

    public String getFecha_prestamo() {
        return this.fecha_prestamo;
    }

    public void setFecha_devolucion_estimada(String f) {
        this.fecha_devolucion_estimada = f;
    }

    public String getFecha_devolucion_estimada() {
        return this.fecha_devolucion_estimada;
    }

    public void setFecha_devolucion_real(String f) {
        this.fecha_devolucion_real = f;
    }

    public String getFecha_devolucion_real() {
        return this.fecha_devolucion_real;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getEstado() {
        return this.estado;
    }
}
