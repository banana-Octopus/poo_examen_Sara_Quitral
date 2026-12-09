package model;

public abstract class Dinosaurio {
    private static final int ALTURA_MINIMA = 10;
    private static final int ALTURA_MAXIMA=3;
//    private static final;


    private String especie;
    private double altura;
    private String color;
    private String nombre;
    private int id;


    protected Dinosaurio(String nombre, String especie, double altura, int id, String color){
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
        if (especie!=null|| especie.isBlank()){
            throw  new IllegalArgumentException("la especie de dinosaurio no debe estar vacia");
        }
        this.especie.trim();
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        if(altura)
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
