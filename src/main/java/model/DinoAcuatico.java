package model;

public class DinoAcuatico extends Dinosaurio{
    private String dieta;
    private String formaDeMoverse;

    public DinoAcuatico(String nombre, String especie, int altura, int id, String color) {
        super(nombre, especie, altura, id, color);
        this.dieta=dieta;
        this.formaDeMoverse = formaDeMoverse;
    }
}
