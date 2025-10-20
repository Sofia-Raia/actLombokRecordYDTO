package org.example.actividad4;

public record ProductoRecord (String codigo, String nombre, double precio) {
    // No se necesita código adicional: Java genera todo automaticamente
    /*
    Un record es una forma especial de clase que se usa para almacenar datos,
    sin tener que escribir todo el código repetitivo que normalmente tiene un POJO:
    Constructores
    Getters
    equals(), hashCode()
    toString()
     */
}
