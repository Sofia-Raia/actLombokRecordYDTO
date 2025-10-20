package org.example.actividad3;

import java.util.ArrayList;
import java.util.List;

public class ProductoMain {
    public static void main(String[] args) {

        // Crear objetos Producto
        Producto p1 = new Producto(101, "Programación en Java", 15000.0, "Sofía Raia");
        Producto p2 = new Producto(102, "Python para Principiantes", 12000.0, "Martín Pérez");

        // Crear objetos ProductoDTO usando setters
        ProductoDTO dto1 = new ProductoDTO();
        dto1.setCodigo(201);
        dto1.setNombre("Java Básico");
        dto1.setPrecio(9000.0);

        ProductoDTO dto2 = new ProductoDTO();
        dto2.setCodigo(202);
        dto2.setNombre("Python Avanzado");
        dto2.setPrecio(14000.0);

        // Guardar en una lista
        List<ProductoDTO> listaProductosDTO = new ArrayList<>();
        listaProductosDTO.add(dto1);
        listaProductosDTO.add(dto2);

        // Mostrar lista en consola
        System.out.println("📘 Lista de ProductosDTO:");
        for (ProductoDTO dto : listaProductosDTO) {
            System.out.println(dto);
        }

        // Mostrar también los productos originales
        System.out.println("\n📗 Lista de Productos:");
        System.out.println(p1);
        System.out.println(p2);
    }
}
