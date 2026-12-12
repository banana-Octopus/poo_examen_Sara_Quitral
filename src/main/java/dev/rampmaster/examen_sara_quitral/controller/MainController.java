package dev.rampmaster.examen_sara_quitral.controller;

import dev.rampmaster.examen_sara_quitral.Dao.DinosauriosDAO;
import dev.rampmaster.examen_sara_quitral.Dao.MyDinosaurioDAO;
import dev.rampmaster.examen_sara_quitral.model.Dinosaurio;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.paint.Color;

public class MainController {

    public final static String ALERTA_EXITO = "registro exitoso";
    public final static String ALERTA_NO_VALIDO = "dato no valido";
    public final static String ALERTA_ELIMINADO = "registro eliminado";
    public final static String ALERTA_NO_SELECCIONADO = "falta de seleccion";
    public final static String ALERTA_LECTURA = "error al leer el archivo";
    public final static String ALERTA_ESCRITURA = "error al escribir archivo";

    private final DinosauriosDAO dao = new MyDinosaurioDAO();

    private final ObservableList<Dinosaurio> dinosaurios= FXCollections.observableArrayList();

    @FXML private ComboBox<String> cmbTipo;
    @FXML private TextField txtEspecie;
    @FXML private TextField txtNombre;
    @FXML private TextField txtAltura;
    @FXML private TextField txtColor;
    @FXML private TextField txtEstado;
    @FXML private TextField txtEdad;
    @FXML private ChoiceBox<String> chbPatron;
    @FXML private TextField txtColorSecundario;
    @FXML private TextField txtDieta;
    @FXML private TextField txtFormaDeMoverse;


    @FXML private TextField txtRut;
    @FXML private TextField txtTelefono;
    @FXML private TextField txtnombreDueño;



    @FXML private Label alertaLabel;



    @FXML private TableView<Dinosaurio>tabla;
    @FXML private TableColumn<Dinosaurio,Number> colId;
    @FXML private TableColumn<Dinosaurio, String> colEspecie;
    @FXML private TableColumn<Dinosaurio, String> colNombre;
    @FXML private TableColumn<Dinosaurio, Double> colAltura;
    @FXML private TableColumn<Dinosaurio, String> colColor;
    @FXML private TableColumn<Dinosaurio, String> colEstado;
    @FXML private TableColumn<Dinosaurio, String> colEdad;
    @FXML private TableColumn<Dinosaurio, Boolean> colPatron;
    @FXML private TableColumn<Dinosaurio, String> colColorSecundario;
    @FXML private TableColumn<Dinosaurio, String> colDieta;
    @FXML private TableColumn<Dinosaurio, String> colFomaDeMoverse;

    @FXML
    public void initialize(){
        cmbTipo.setItems(FXCollections.observableArrayList("terrestre","acuatico","semiacuatico"));

        colId.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getId()));
        colEspecie.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getEspecie()));
        colNombre.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getAltura()).asString());
        colColor.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getColor()));
        colEstado.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getEstadoDinosaurio()));
//        limpiarFormulario();
//        cargarTabla();
    }

    @FXML
    public void onReguistrar(){
        try{
            String Tipo=cmbTipo.getValue();
            String especie=txtEspecie.getText();
            String nombre=txtNombre.getText();
            double altura = Double.parseDouble(txtAltura.getText());
            String color= txtColor.getText();
            String estado=txtEstado.getText();
            String edad =txtEdad.getText();
            boolean patron=chbPatron.isPressed();
            String colorSecundario=txtColorSecundario.getText();
            String dieta=txtDieta.getText();
            String formaDeMoverse=txtFormaDeMoverse.getText();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void Limpiar(){
        txtEspecie.clear();
        txtNombre.clear();
        txtAltura.clear();
        txtColor.clear();
        txtEstado.clear();
        txtEdad.clear();
        chbPatron.isDisable();
        txtColorSecundario.clear();
        txtDieta.clear();
        txtFormaDeMoverse.clear();
    }

    @FXML
    public void LimpiarDueño(){
        txtRut.clear();
        txtnombreDueño.clear();
        txtTelefono.clear();
    }

    private void CantidadDeDinosaurios(){
        int maxTerrestre =10;
        int maxAcuatico=6;
        int maxSemiAcuatico=6;

    }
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
