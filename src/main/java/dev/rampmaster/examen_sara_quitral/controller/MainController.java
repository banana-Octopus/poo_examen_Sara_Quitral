package dev.rampmaster.examen_sara_quitral.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;

public class MainController {

    public final static String ALERTA_EXITO = "registro exitoso";
    public final static String ALERTA_NO_VALIDO = "dato no valido";
    public final static String ALERTA_ELIMINADO = "registro eliminado";
    public final static String ALERTA_NO_SELECCIONADO = "falta de seleccion";
    public final static String ALERTA_LECTURA = "error al leer el archivo";
    public final static String ALERTA_ESCRITURA = "error al escribir archivo";


    @FXML private Label alertaLabel;




    private void setAlertaLabelMensaje(String mensaje, String tipo){
        if(mensaje==null||mensaje.trim().isEmpty()){
            mensaje= tipo;
        }else{
            mensaje = tipo + ":"+mensaje;
        }
        switch (tipo){
            case ALERTA_EXITO:
                this.alertaLabel.setVisible(true);
                this.alertaLabel.setTextFill(Color.GREEN);
                break;


            case ALERTA_NO_VALIDO:
                this.alertaLabel.setVisible(true);
                this.alertaLabel.setTextFill(Color.RED);
                break;

            case ALERTA_NO_SELECCIONADO:
                this.alertaLabel.setVisible(true);
                this.alertaLabel.setTextFill(Color.RED);
                break;

            case ALERTA_ELIMINADO:
                this.alertaLabel.setVisible(true);
                this.alertaLabel.setTextFill(Color.GREEN);
                break;

            case ALERTA_ESCRITURA:
                this.alertaLabel.setVisible(true);
                this.alertaLabel.setTextFill(Color.RED);
                break;

            case ALERTA_LECTURA:
                this.alertaLabel.setVisible(true);
                this.alertaLabel.setTextFill(Color.RED);
                break;
        }

        this.alertaLabel.setText(mensaje);

    }
}
