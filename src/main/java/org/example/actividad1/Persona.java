package org.example.actividad1;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor   // Genera constructor con todos los atributos
@NoArgsConstructor    // Genera constructor vacío
public class Persona {
    private String nombre;
    private int edad;
}