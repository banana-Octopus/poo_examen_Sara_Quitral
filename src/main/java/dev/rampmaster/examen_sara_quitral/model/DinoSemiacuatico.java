package dev.rampmaster.examen_sara_quitral.model;

public abstract class DinoSemiacuatico  extends Dinosaurio{
    private static final int PRECIO_BASE_SEMIACUATICO=35000;

    private String dieta;
    private String colorSecundario;
    private String edad;
    private boolean patron;




    public DinoSemiacuatico(String nombre, String especie, double altura, int id, String color, int precioFinal, String estadoDinosaurio) {
        super(nombre, especie, altura, id, color, precioFinal, estadoDinosaurio);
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
        this.dieta = dieta.trim().toLowerCase();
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
        this.edad = edad.trim().toLowerCase();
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
            setPrecioFinal= PRECIO_BASE_SEMIACUATICO;
        } else if (edad.equals("adolecente")) {
            setPrecioFinal= PRECIO_BASE_SEMIACUATICO *2;
        } else if (edad.equals("adulto")) {
            setPrecioFinal= PRECIO_BASE_SEMIACUATICO *3;
        }
        if (patron==true){
            setPrecioFinal= (int) (PRECIO_BASE_SEMIACUATICO *0.90);
        }
        if (getAltura() >=0.6 && getAltura()<30){
            setPrecioFinal= (int) (PRECIO_BASE_SEMIACUATICO*0.75);
        } else if (getAltura()>=1 ) {
            setPrecioFinal=(int) (PRECIO_BASE_SEMIACUATICO*0.60);

        }
    }
    @Override
    public String generarFichaCuidados() {
        return "";
    }
}
