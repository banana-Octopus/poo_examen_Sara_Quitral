package model;

import java.util.List;

public abstract class DinoSemiacuatico  extends Dinosaurio{
    private String dieta;
    private String colorSecundario;
    private String edad;
    private boolean patron;



    public DinoSemiacuatico(String nombre, String especie, int altura, int id, String color) {
        super(nombre, especie, altura, id, color);
        this.dieta = dieta;
        this.colorSecundario =colorSecundario;
        this.edad = edad;
        this.patron = patron;

    }
}
