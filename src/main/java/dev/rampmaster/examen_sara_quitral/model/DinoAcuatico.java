package dev.rampmaster.examen_sara_quitral.model;

public class DinoAcuatico extends Dinosaurio{
    private static final int PRECIO_BASE_ACUATICO = 30000;

    private String dieta;
    private String formaDeMoverse;

    public DinoAcuatico(String nombre, String especie, int altura, int id, String color, int precioFinal, String estadoDinosaurio) {
        super(nombre, especie, altura, id, color, precioFinal, estadoDinosaurio);
        setDieta(dieta);
        setFormaDeMoverse(formaDeMoverse);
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


    public String getFormaDeMoverse() {
        return formaDeMoverse;
    }

    public void setFormaDeMoverse(String formaDeMoverse) {
        if (formaDeMoverse==null||formaDeMoverse.isBlank()) {
            throw new IllegalArgumentException("el campo no debe de estar vacio");
        }
        if (formaDeMoverse.equals("aletas") || formaDeMoverse.equals("patitas") || formaDeMoverse.equals("tentaculos")){
            this.formaDeMoverse=formaDeMoverse.trim().toLowerCase();

        }else {
            throw new IllegalArgumentException("el dinosario solo puede tener, aletas, patitas o tentaculos");
        }

    }

    @Override
    public void setPrecioFinal (int setPrecioFinal){
        if (getAltura() >=0.6 && getAltura()<30){
            setPrecioFinal= (int) (PRECIO_BASE_ACUATICO*0.15);
        } else if (getAltura()>=1 ) {
            setPrecioFinal=(int) (PRECIO_BASE_ACUATICO*0.30);
        }
    }

    @Override
    public String generarFichaCuidados() {
        return "";
    }
}
