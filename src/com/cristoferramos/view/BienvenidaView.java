/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cristoferramos.view;

import javafx.scene.layout.VBox;

/**
 *
 * @author informatica
 */
public class BienvenidaView {
    private static BienvenidaView instanciaBienvenidaView;
    
    public BienvenidaView(){
    }

    public static BienvenidaView getInstanciaBienvenidaView() {
        return instanciaBienvenidaView;
    }

    public static void setInstanciaBienvenidaView(BienvenidaView instanciaBienvenidaView) {
        BienvenidaView.instanciaBienvenidaView = instanciaBienvenidaView;
    }
    
}
