package model;

public abstract class DinoTerrestre extends Dinosaurio{
    private String colorSecundario;
    private String edad;
    private boolean patron;

    public DinoTerrestre(String nombre, String especie, int altura, int id, String color) {
        super(nombre, especie, altura, id, color);
        this.colorSecundario = colorSecundario;
        this.edad = edad;
        this.patron = patron;
    }
}
