package dev.rampmaster.examen_sara_quitral.controller;

import dev.rampmaster.examen_sara_quitral.Dao.DinosauriosDAO;
import dev.rampmaster.examen_sara_quitral.Dao.MyDinosaurioDAO;
import dev.rampmaster.examen_sara_quitral.model.Dinosaurio;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.paint.Color;

public class MainController {

    public final static String ALERTA_EXITO = "registro exitoso";
    public final static String ALERTA_NO_VALIDO = "dato no valido";
    public final static String ALERTA_ELIMINADO = "registro eliminado";
    public final static String ALERTA_NO_SELECCIONADO = "falta de seleccion";
    public final static String ALERTA_LECTURA = "error al leer el archivo";
    public final static String ALERTA_ESCRITURA = "error al escribir archivo";

    private final DinosauriosDAO dao=MyDinosaurioDAO;

    private final ObservableList<Dinosaurio> datos = FXCollections.observableArrayList();

    @FXML private Label alertaLabel;
    @FXML private TableView<Dinosaurio>tabla;
    @FXML private TableColumn<Dinosaurio,Number> colId;
    @FXML private TableColumn<Dinosaurio, String> colEspecie;
    @FXML private TableColumn<Dinosaurio, String> colNombre;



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
