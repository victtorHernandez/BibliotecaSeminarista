/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author yugen
 */
public class Categoria {
    private int categoria_id;
    private String nombreCategoria, estadoCategoria;
    
    public Categoria(String nombreCategoria, String estadoCategoria, int categoria_id){
        this.nombreCategoria = nombreCategoria;
        this.estadoCategoria = estadoCategoria;
        this.categoria_id = categoria_id;
    }
    
    public Categoria(){
        
    }
    
    public void setNombreCategoria(String nombreCategoria){
        this.nombreCategoria = nombreCategoria;
    }
    
    public String getNombreCategoria(){
        return this.nombreCategoria;
    }
    
    public void setEstadoCategoria(String estadoCategoria){
        this.estadoCategoria = estadoCategoria;
    }
    
    public String getEstadoCategoria(){
        return this.estadoCategoria;
    }
    
    
    public void setCategoria_id(int id){
        this.categoria_id = id;
    }

    public int getCategoria_id(){
        return this.categoria_id;
    }

    
    @Override
    public String toString() {
        return nombreCategoria;
    }


}
