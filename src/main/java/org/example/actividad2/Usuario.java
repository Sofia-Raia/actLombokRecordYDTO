package org.example.actividad2;

import lombok.Builder;
import lombok.Data;

@Data       // Genera getters, setters, toString, equals, hashCode
@Builder    // Permite usar el patrón Builder
public class Usuario {
    private int id;
    private String nombre;
    private String email;
}
