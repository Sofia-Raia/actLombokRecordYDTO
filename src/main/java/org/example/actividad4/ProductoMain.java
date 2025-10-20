package org.example.actividad4;

import java.util.ArrayList;
import java.util.List;

public class ProductoMain {
    public static void main(String[] args) {

        // Instanciar Productos clásicos (POJO)
        Producto p1 = new Producto("A101", "Monitor 24\"", "HP", 85000.0);
        Producto p2 = new Producto("A102", "Teclado Mecánico", "Logitech", 32000.0);
        Producto p3 = new Producto("A103", "Mouse Inalámbrico", "Redragon", 18000.0);

        // Instanciar ProductoRecord directamente
        ProductoRecord pr1 = new ProductoRecord("B201", "Notebook Lenovo", 450000.0);
        ProductoRecord pr2 = new ProductoRecord("B202", "Impresora Epson", 120000.0);

        // Instanciar ProductoRecord a partir de los objetos Producto
        ProductoRecord pr3 = new ProductoRecord(p1.getCodigo(), p1.getNombre(), p1.getPrecio());
        ProductoRecord pr4 = new ProductoRecord(p2.getCodigo(), p2.getNombre(), p2.getPrecio());
        ProductoRecord pr5 = new ProductoRecord(p3.getCodigo(), p3.getNombre(), p3.getPrecio());

        // Guardar los ProductoRecord en una lista
        List<ProductoRecord> listaRecords = new ArrayList<>();
        listaRecords.add(pr1);
        listaRecords.add(pr2);
        listaRecords.add(pr3);
        listaRecords.add(pr4);
        listaRecords.add(pr5);

        // Mostrar en consola
        System.out.println("📦 Lista de ProductoRecord:");
        for (ProductoRecord record : listaRecords) {
            System.out.println(record);
        }

        System.out.println("\n🧰 Lista de Productos clásicos:");
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);
    }
}
