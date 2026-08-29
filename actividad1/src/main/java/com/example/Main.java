package com.example;

public class Main {

    public static void main(String[] args) {

        Product producto1 = new Product("P123", "Laptop", 1200.0, 50);
        Product producto2 = new Product("P456", "Mouse", 25.0, 100);

        System.out.println("Productos iniciales:");
        System.out.println(producto1);
        System.out.println(producto2);

        producto1.setPrice(1100.0);
        producto1.setStock(45);

        producto2.setName("Mouse inalámbrico");
        producto2.setStock(80);

        System.out.println("\nProductos después de modificar:");
        System.out.println(producto1);
        System.out.println(producto2);
    }
}