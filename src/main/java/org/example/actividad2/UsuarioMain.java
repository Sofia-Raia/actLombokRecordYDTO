package org.example.actividad2;

public class UsuarioMain {
    public class Main {
        public static void main(String[] args) {

            // Crear instancias utilizando el patrón Builder
            Usuario usuario1 = Usuario.builder()
                    .id(1)
                    .nombre("Sofía Raia")
                    .email("sofia@gmail.com")
                    .build();

            Usuario usuario2 = Usuario.builder()
                    .id(2)
                    .nombre("Martín Pérez")
                    .email("martin@gmail.com")
                    .build();

            // Imprimir los datos en consola
            System.out.println(usuario1);
            System.out.println(usuario2);
        }
    }

}
