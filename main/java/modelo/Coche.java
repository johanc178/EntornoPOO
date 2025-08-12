package main.java.modelo;

public class Coche {
    private String marca;
    private String modelo;

    public Coche() {
        this.marca = "Desconocida";
        this.modelo = "Genérico";
    }

    public Coche(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    @Override
    public String toString() {
        return "Marca: " + marca + ", Modelo: " + modelo;
    }

}
