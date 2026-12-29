


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;


public class Usuario {

    private int usuarioId;
    private String numeroDocumento;
    private String clave;
    private String nombre;
    private String apellidos;
    private String correoElectronico;
    private String fotoPerfil;
    private String fechaCreacion;
    private String rol;

    public Usuario(String numeroDocumento, String clave) {
        this.numeroDocumento = numeroDocumento;
        this.clave = clave;
    }

    public void setUsuarioId(int usuarioId) {
        this.usuarioId = usuarioId;
    }

    public int getUsuarioId() {
        return this.usuarioId;
    }

    public Usuario() {
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public String getNumeroDocumento() {
        return this.numeroDocumento;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    public String getClave() {
        return this.clave;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getApellidos() {
        return this.apellidos;
    }

    public void setCorreoElectronico(String correo_electronico) {
        this.correoElectronico = correo_electronico;
    }

    public String getCorreoElectronico() {
        return this.correoElectronico;
    }

    public void setFotoPerfil(String fotoPerfil) {
        this.fotoPerfil = fotoPerfil;
    }

    public String getFotoPerfil() {
        return this.fotoPerfil;
    }

    public void setfechaCreacion(String fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getFechaCreacion() {
        return this.fechaCreacion;
    }

    // --- NUEVOS MÉTODOS PARA EL ROL ---
    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getRol() {
        return this.rol;
    }
}
