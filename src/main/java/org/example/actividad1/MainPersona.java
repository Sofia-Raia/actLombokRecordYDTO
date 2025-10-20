package org.example.actividad1;

public class MainPersona {
    public static void main(String[] args) {

        // Instancia utilizando el constructor lleno
        Persona persona1 = new Persona("Sofía", 28);

        // Instancia utilizando el constructor vacío
        Persona persona2 = new Persona();
        persona2.setNombre("Martín");
        persona2.setEdad(30);

        // Mostrar atributos en consola
        System.out.println("Persona 1: " + persona1.getNombre() + ", " + persona1.getEdad() + " años");
        System.out.println("Persona 2: " + persona2.getNombre() + ", " + persona2.getEdad() + " años");
    }
}
