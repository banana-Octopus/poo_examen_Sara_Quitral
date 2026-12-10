package model;

import java.util.List;

public abstract class DinoTerrestre extends Dinosaurio{
    private String colorSecundario;
    private String edad;
    private boolean patron;
    protected static final List<String> Patrones=List.of("marmolado", "rayas", "manchas", "tuxedo", "flores", "rayas y manchas");


    public DinoTerrestre(String nombre, String especie, double altura, int id, String color) {
        super(nombre, especie, altura, id, color);
        this.colorSecundario = colorSecundario;
        this.edad = edad;
        this.patron = patron;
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
