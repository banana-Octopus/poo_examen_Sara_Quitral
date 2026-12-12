package dev.rampmaster.examen_sara_quitral.model;

import java.util.List;

public abstract class Dueno {
    private int rut;
    private String nombreDueno;
    private int telefono;
    protected static final List<Dinosaurio> dinosaurios = List.of();

    public Dueno(int rut, String nombreDueno, int telefono) {
        setRut(rut);
        setNombreDueno(nombreDueno);
        setTelefono(telefono);

    }

    public int getRut() {
        return rut;
    }

    public void setRut(int rut) {
        if (rut!=12){
            throw new IllegalArgumentException("inserte un rut valido, sin puntos ni guion");
        }
        this.rut = rut;
    }

    public String getNombreDueno() {
        return nombreDueno;
    }

    public void setNombreDueno(String nombreDueno) {
        if(nombreDueno==null||nombreDueno.isBlank()){
            throw new IllegalArgumentException("el nombre no puede quedar vacio");
        }
        this.nombreDueno = nombreDueno.trim().toLowerCase();
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        if(telefono!=9){
            throw new IllegalArgumentException("el telefono debe tener 9 digitos");
        }
        this.telefono = telefono;
    }

    //Máximo 3 dinosaurios por dueño.
    public void ComprarDinosaurio(Dinosaurio dinosaurio){
        if(dinosaurio==null){
            throw new IllegalArgumentException("el dinosaurio no debe ser nulo");
        }
        if(dinosaurios.size()>3){
            throw new IllegalArgumentException("el dueño ya tiene 3 dinosaurios");
        }
        dinosaurios.add(dinosaurio);
        dinosaurio.setEstadoDinosaurio("vendido");

    }
}
