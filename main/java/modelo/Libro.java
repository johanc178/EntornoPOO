package main.java.modelo;

public class Libro {
    private String titulo;
    private String autor;

    public Libro() {
        this.titulo = "Sin título";
        this.autor = "Anónimo";
    }

    public Libro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }

    @Override
    public String toString() {
        return "Título: " + titulo + ", Autor: " + autor;
    }

}
