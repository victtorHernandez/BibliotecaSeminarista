/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author yugen
 */
public class Dewey {
    private String codigo_general, nombre;
    
    public Dewey(String codigo_general, String nombre){
        this.codigo_general = codigo_general;
        this.nombre = nombre;
    }
    
    public Dewey(){
        
    }
    
    public void setCodigo_general(String codigo_general){
        this.codigo_general = codigo_general;
    }
    public String getCodigo_general(){
        return this.codigo_general;
    }
    
    public void setNombreDewey(String nombre){
        this.nombre = nombre;
    }
    
    public String getNombreDewey(){
        return this.nombre;
    }
}
