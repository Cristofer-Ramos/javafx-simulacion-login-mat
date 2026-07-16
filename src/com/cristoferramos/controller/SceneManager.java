/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cristoferramos.controller;

import com.cristoferramos.view.LoginView;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javax.swing.JOptionPane;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;
/**
 *
 * @author Cristofer Ramos
 */
public class SceneManager{
    
    private static SceneManager instanciaSceneManager;
    private Stage escenarioPrincipal;
    private Stage escenarioSecundario;
    private Scene escenaPrincipal;
    
    
    private SceneManager(){}
    
    public void cambiarEscenaPrincipal(Pane panel, int ancho, int alto){
        try{
            escenaPrincipal = new Scene(panel, ancho, alto);
            escenarioPrincipal.setScene(escenaPrincipal);
            escenarioPrincipal.sizeToScene();
            escenarioPrincipal.show();
        }catch(NullPointerException objetoNulo){
            
        }
    }
    
    public void ventanaLogin(){
        try{
            this.escenarioPrincipal.initStyle(StageStyle.TRANSPARENT);
            LoginView login = LoginView.getInstanciaLoginView();
            cambiarEscenaPrincipal(login, 450, 500);
            this.escenaPrincipal.setFill(Color.TRANSPARENT);
            new LoginController (login);
        }catch(NullPointerException objetoNulo){
            JOptionPane.showMessageDialog(null, "Error de objeto nulo: Ventana Login");
            objetoNulo.printStackTrace(); // imprime todo el camino hacia el error
         }catch (Exception errorPadre){
           JOptionPane.showMessageDialog(null, "Error padre: VentanaLogin");
           errorPadre.printStackTrace();
        }
    }
    
    public class BienvenidaView extends VBox{
        public BienvenidaView() {
            setAlignment(Pos.CENTER);
            setSpacing(15);
            Label lblBienvenida = new Label("¡Bienvenido!");
            getChildren().add(lblBienvenida);
        }
    }
    
    public void ventanaBienvenida(){
        try{
            escenarioSecundario = new Stage();
            this.escenarioSecundario.initStyle(StageStyle.TRANSPARENT);
            this.escenarioSecundario.initModality(Modality.APPLICATION_MODAL);
            BienvenidaView bienvenida = new BienvenidaView();
            escenaPrincipal = new Scene(bienvenida, 200, 300);
            this.escenarioSecundario.setScene(escenaPrincipal);
            this.escenarioSecundario.sizeToScene();
            this.escenarioSecundario.showAndWait();
            
        }catch(NullPointerException objetoNulo){
            JOptionPane.showMessageDialog(null, "Error de objeto nulo: Ventana Bienvenida");
            objetoNulo.printStackTrace(); // imprime todo el camino hacia el error
        }catch (Exception errorPadre){
            JOptionPane.showMessageDialog(null, "Error padre: Ventana Bienvenida");
            errorPadre.printStackTrace();
        }
    }
        
    public static SceneManager getInstanciaSceneManager(){
        if(instanciaSceneManager == null){
           instanciaSceneManager = new SceneManager();
        }
        return instanciaSceneManager;
    }

    public Stage getEscenarioPrincipal() {
        return escenarioPrincipal;
    }

    public Stage getEscenarioSecundario() {
        return escenarioSecundario;
    }

    public Scene getEscenaPrincipal() {
        return escenaPrincipal;
    }

    public static void setInstanciaSceneManager(SceneManager instanciaSceneManager) {
        SceneManager.instanciaSceneManager = instanciaSceneManager;
    }

    public void setEscenarioPrincipal(Stage escenarioPrincipal) {
        this.escenarioPrincipal = escenarioPrincipal;
    }

    public void setEscenarioSecundario(Stage escenarioSecundario) {
        this.escenarioSecundario = escenarioSecundario;
    }

    public void setEscenaPrincipal(Scene escenaPrincipal) {
        this.escenaPrincipal = escenaPrincipal;
    }
}
 