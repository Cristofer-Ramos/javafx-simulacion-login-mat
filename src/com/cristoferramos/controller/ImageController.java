/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cristoferramos.controller;

import javafx.scene.image.Image;


/**
 *
 * @author Cristofer Ramos
 */
public class ImageController{
private final String RUTA_IMAGE = "/com/cristoferramos/resources/";
    
    /**
     * Metodo que utiliza el patron Factory, para crear diferentes imagenes y retornaras
     * @param nombreImagen El nombre de la imagen a crear
     * @return La imagen a mostrar
     */
    
    //metodo para crear imagenes y se llamara factory
    public Image getImageLogin( String nombreImagen){
        Image imagenAMostrar;
        switch (nombreImagen){
            case "logo":
                imagenAMostrar = new Image(RUTA_IMAGE+"Login-Usuario.png");
                break;
            default:
                 imagenAMostrar = new Image(RUTA_IMAGE+"Login-Usuario.png");
        }
        return imagenAMostrar;
    } 
}
