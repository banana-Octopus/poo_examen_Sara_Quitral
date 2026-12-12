package dev.rampmaster.examen_sara_quitral.model;

import java.util.List;

public abstract class Dinosaurio implements  Cuidable{
//    private static final;
    protected static final List<String> colores=List.of("rojo", "naranja", "amarillo", "verde", "azul", "morado", "negro", "blanco");


    private String especie;
    private double altura;
    private String color;
    private String nombre;
    private int id;
    private int precioFinal;
    private String estadoDinosaurio;


    protected Dinosaurio(String nombre, String especie, double altura, int id, String color, int precioFinal, String estadoDinosaurio){
        setEspecie(especie);
        setAltura(altura);
        setColor(color);
        setNombre(nombre);
        setId(id);
        setPrecioFinal(precioFinal);
        setEstadoDinosaurio(estadoDinosaurio);

    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
        if (especie==null|| especie.isBlank()){
            throw  new IllegalArgumentException("la especie de dinosaurio no debe estar vacia");
        }
        this.especie.trim();
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) throws IllegalArgumentException {
        if (altura < 0.1) {
            throw new IllegalArgumentException("la altura del dinosaurio debe ser mayor a 10 cm");
        } else if (altura > 30.0) {
            throw new IllegalArgumentException("la altura del dinosaurio debe ser menor a 30 metros");
        }
        this.altura=altura;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        if(color==null||color.isBlank()){
            throw new IllegalArgumentException("el dinosaurio debe tener un color base");
        }
        String colorBase=color.trim().toLowerCase();
        if(!colores.contains(colorBase)){
            throw new IllegalArgumentException("color no permitido");
        }
        this.color = colorBase;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if(nombre==null||nombre.isBlank()){
            throw new IllegalArgumentException("el nombre del dinosaurio no debe estar vacio");
        } else if (nombre.trim().length()>30) {
            throw new IllegalArgumentException("el nombre debe tener maximo 30 caracteres");
        }
        this.nombre=nombre;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id !=3){
            throw new IllegalArgumentException("el id debe tener 3 digitos");
        }
        this.id = id;
    }

    public int getPrecioFinal() {
        return precioFinal;
    }

    public void setPrecioFinal(int precioFinal) {
        this.precioFinal = precioFinal;
    }

    public String getEstadoDinosaurio() {
        return estadoDinosaurio;
    }

    public void setEstadoDinosaurio(String estadoDinosaurio) {
        if (estadoDinosaurio.equals("incuvacion") || estadoDinosaurio.equals("disponible") || estadoDinosaurio.equals("vendido")) {
            this.estadoDinosaurio = estadoDinosaurio.trim().toLowerCase();
        } else {
            throw new IllegalArgumentException("los estados solo pueden ser incuvacion, disponible y vendido");
        }
    }

}