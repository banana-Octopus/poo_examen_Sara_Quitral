package model;

import java.util.List;

public abstract class DinoSemiacuatico  extends Dinosaurio{
    private String dieta;
    private String colorSecundario;
    private String edad;
    private boolean patron;



    public DinoSemiacuatico(String nombre, String especie, double altura, int id, String color) {
        super(nombre, especie, altura, id, color);
        this.dieta = dieta;
        this.colorSecundario =colorSecundario;
        this.edad = edad;
        this.patron = patron;

    }

    public String getDieta() {
        return dieta;
    }

    public void setDieta(String dieta) {
        if(dieta==null||dieta.isBlank()){
            throw new IllegalArgumentException("la dieta no debe ser nula");
        }
        if(dieta!="carnivora"||dieta!="herbivora"||dieta!="omnivora"){
            throw new IllegalArgumentException("la dieta debe ser, canivora, herbivora o omnivora");
        }
        this.dieta = dieta;
    }

    public String getColorSecundario() {
        return colorSecundario;
    }

    public void setColorSecundario(String colorSecundario) {
        colorSecundario= String.valueOf(Dinosaurio.colores);
        this.colorSecundario = colorSecundario;
    }

    public String getEdad() {
        return edad;
    }

    public void setEdad(String edad) {
        if (edad!="bebe"||edad!="adolecente"||edad!="adulto"){
            throw new IllegalArgumentException("la edad, debe ser bebe, adolecente o adulto");
        }
        this.edad = edad;
    }

    public boolean isPatron() {
        return patron;
    }

    public void setPatron(boolean patron) {
        if(patron==false) {
            setColorSecundario(null);
            setPatrones(null);
        }
        this.patron = patron;
    }
    public String setPatrones(String patrones) throws IllegalArgumentException {
        if(this.patron==true){
            return patrones;
        }else {
            throw new IllegalArgumentException("debes poner un patron valido");
        }
    }
}
