package model;

public abstract class Dinosaurio {
    private String especie;
    private int altura;
    private String color;
    private String nombre;
    private int id;


    public Dinosaurio(String nombre, String especie, int altura, int id, String color){
        this.especie =especie;
        this.altura = altura;
        this.color = color;
        this.nombre = nombre;
        this.id = id;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public int getAltura() {
        return altura;
    }

    public void setAltura(int altura) {
        this.altura = altura;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
