package main.java.modelo;

public class Main {
    public static void main(String[] args) {
    
        Persona persona1 = new Persona();
        Persona persona2 = new Persona("Juan", 25);

        Coche coche1 = new Coche();
        Coche coche2 = new Coche("Toyota", "Corolla");

    
        Libro libro1 = new Libro();
        Libro libro2 = new Libro("El Quijote", "Miguel de Cervantes");

        System.out.println(persona1);
        System.out.println(persona2);
        System.out.println(coche1);
        System.out.println(coche2);
        System.out.println(libro1);
        System.out.println(libro2);
    }
}
