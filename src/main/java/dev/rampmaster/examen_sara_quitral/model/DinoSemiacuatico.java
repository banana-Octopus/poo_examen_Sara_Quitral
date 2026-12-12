package dev.rampmaster.examen_sara_quitral.model;

public class DinoSemiacuatico  extends Dinosaurio{
    private static final int PRECIO_BASE_SEMIACUATICO=35000;

    private String dieta;
    private String colorSecundario;
    private String edad;
    private boolean patron;


    public DinoSemiacuatico(String nombre, String especie, double altura, int id, String color, int precioFinal, String estadoDinosaurio) {
        super(nombre, especie, altura, id, color, precioFinal, estadoDinosaurio);
        setDieta(dieta);
        setColorSecundario(colorSecundario);
        setEdad(edad);
        setPatron(patron);
    }

    public String getDieta() {
        return dieta;
    }

    public void setDieta(String dieta) {
        if(dieta==null||dieta.isBlank()){
            throw new IllegalArgumentException("la dieta no debe ser nula");
        }
        if(dieta.equals("carnivora") || dieta.equals("herbivora") || dieta.equals("omnivora")){
            this.dieta = dieta.trim().toLowerCase();
            }else{
            throw new IllegalArgumentException("la dieta debe ser, canivora, herbivora o omnivora");
        }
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
        if(patron==true){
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
            setPrecioFinal= (int) (PRECIO_BASE_SEMIACUATICO *0.10);
        }
        if (getAltura() >=0.6 && getAltura()<30){
            setPrecioFinal= (int) (PRECIO_BASE_SEMIACUATICO*0.15);
        } else if (getAltura()>=1 ) {
            setPrecioFinal=(int) (PRECIO_BASE_SEMIACUATICO*0.30);

        }
    }
    @Override
    public String generarFichaCuidados() {
        return "";
    }
}
