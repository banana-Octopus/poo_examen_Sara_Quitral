package model;

public class DinoAcuatico extends Dinosaurio{
    private String dieta;
    private String formaDeMoverse;

    public DinoAcuatico(String nombre, String especie, int altura, int id, String color) {
        super(nombre, especie, altura, id, color);
        this.dieta=dieta;
        this.formaDeMoverse = formaDeMoverse;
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


    public String getFormaDeMoverse() {
        return formaDeMoverse;
    }

    public void setFormaDeMoverse(String formaDeMoverse) {
        if (formaDeMoverse==null||formaDeMoverse.isBlank()) {
            throw new IllegalArgumentException("el campo no debe de estar vacio");
        }
        if (formaDeMoverse!="aletas"||formaDeMoverse!="patitas"||formaDeMoverse!="tentaculos"){
            throw new IllegalArgumentException("el dinosario solo puede tener, aletas, patitas o tentaculos");
        }
        this.formaDeMoverse=formaDeMoverse;
    }
}
