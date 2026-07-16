/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cristoferramos.model;

/**
 *
 * @author Cristofer Ramos
 */
public class Usuario {
    private String nombreUusario;
    private String password;
    private String nombreCompleto;
    private Rol rol;
   
    public Usuario(){}
    
    public Usuario(String nombreUusario, String password, String nombreCompleto, Rol rol){
        this.nombreUusario = nombreUusario;
        this.password = password;
        this.nombreCompleto = nombreCompleto;
        this.rol = rol;
    }
    
    public String getNombreUusario() {
        return nombreUusario;
    }

    public String getPassword() {
        return password;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public Rol getRol() {
        return rol;
    }

    public void setNombreUusario(String nombreUusario) {
        this.nombreUusario = nombreUusario;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
    }
    
}
