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
        this.dieta = dieta;
    }

    public String getFormaDeMoverse() {
        return formaDeMoverse;
    }

    public void setFormaDeMoverse(String formaDeMoverse) {
        this.formaDeMoverse = formaDeMoverse;
    }
}
