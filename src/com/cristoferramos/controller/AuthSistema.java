/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cristoferramos.controller;

import com.cristoferramos.model.Rol;
import com.cristoferramos.model.Usuario;
import java.util.ArrayList;

/**
 *
 * @author informatica
 */
public class AuthSistema {
    private static ArrayList<Usuario> listaUsuarios = new ArrayList<>();

    public AuthSistema() {
        Usuario usuarioAdmin = new Usuario("admin", "admin", "admin", Rol.ADMIN);
        Usuario usuarioUser = new Usuario("user", "user", "user", Rol.USER);
        Usuario userYo = new Usuario("Cristofer", "12345", "Cristofer Ramos", Rol.USER);
        
        listaUsuarios.add(usuarioAdmin);
        listaUsuarios.add(usuarioUser);
        listaUsuarios.add(userYo);
    }
    
    public Usuario login(String nombreUsuario, String clave){
        for (Usuario usuarioBuscado : listaUsuarios)
            
            if(usuarioBuscado.getNombreUusario().equals(nombreUsuario)
                    && usuarioBuscado.getPassword().equals(clave)){
              return usuarioBuscado;
         }
        return null;
    }
    
    public static ArrayList<Usuario> getListaUsuarios(){
        return listaUsuarios;
    }
    
    
}
