package dev.rampmaster.examen_sara_quitral.model;

import java.util.List;
import java.util.Objects;

public class DinoTerrestre extends Dinosaurio{
    private static final int PRECIO_BASE_TERRESTRE = 20000;

    private String colorSecundario;
    private String edad;
    private boolean patron;
    protected static final List<String> patrones=List.of("marmolado", "rayas", "manchas", "tuxedo", "flores", "rayas y manchas");


    public DinoTerrestre(String nombre, String especie, double altura, int id, String color, int precioFinal, String estadoDinosaurio) {
        super(nombre, especie, altura, id, color, precioFinal, estadoDinosaurio);
        setColorSecundario(colorSecundario);
        setEdad(edad);
        setPatron(patron);
    }

    public String getColorSecundario() {
        return colorSecundario;
    }

    public void setColorSecundario(String colorSecundario) {
        colorSecundario= String.valueOf(Dinosaurio.colores);
        this.colorSecundario = colorSecundario;
        if(colorSecundario != null && colorSecundario.trim().toLowerCase().equalsIgnoreCase(getColor())){
            throw new IllegalArgumentException("el color secundario no debe ser igual al color base");
        }
    }

    public String getEdad() {
        return edad;
    }

    public void setEdad(String edad) {
        if (edad.equals("bebe") || edad.equals("adolecente") || edad.equals("adulto")) {
            this.edad = edad;
        } else {
            throw new IllegalArgumentException("la edad, debe ser bebe, adolecente o adulto");
        }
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
    @Override
    public void setPrecioFinal (int setPrecioFinal){
        if (edad.equals("bebe")){
            setPrecioFinal= PRECIO_BASE_TERRESTRE;
        } else if (edad.equals("adolecente")) {
            setPrecioFinal= PRECIO_BASE_TERRESTRE *2;
        } else if (edad.equals("adulto")) {
            setPrecioFinal= PRECIO_BASE_TERRESTRE *3;
        }
        if (patron==true){
            setPrecioFinal= (int) (PRECIO_BASE_TERRESTRE *0.10);
        }
        if (getAltura() >=0.6 && getAltura()<30){
            setPrecioFinal= (int) (PRECIO_BASE_TERRESTRE*0.15);
        } else if (getAltura()>=1 && edad.equals("adulto")) {
            setPrecioFinal=(int) (PRECIO_BASE_TERRESTRE*0.30);

        }
    }
    @Override
    public String generarFichaCuidados() {
        return "";
    }
}
