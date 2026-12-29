/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bibliotecarioActualizarEstado.model;

/**
 *
 * @author USUARIO
 */


public class ActualizarEstado {

    private String materialId;
    private String nuevoEstado;
    private String motivo;
    private String usuarioId;

    public ActualizarEstado(String materialId, String nuevoEstado, String motivo, String usuarioId) {
        this.materialId = materialId;
        this.nuevoEstado = nuevoEstado;
        this.motivo = motivo;
        this.usuarioId = usuarioId;
    }

    public String getMaterialId() {
        return materialId;
    }

    public String getNuevoEstado() {
        return nuevoEstado;
    }

    public String getMotivo() {
        return motivo;
    }

    public String getUsuarioId() {
        return usuarioId;
    }
}
