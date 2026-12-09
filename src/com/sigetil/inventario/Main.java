package com.sigetil.inventario;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        ProductoDAO productoDAO = new ProductoDAO();

        Producto nuevoProducto = new Producto("Arroz integral 1kg", "Bolsa de arroz integral", 4500.00, 25, 1, 1);
        System.out.println("Insertado: " + productoDAO.insertarProducto(nuevoProducto));

        List<Producto> productos = productoDAO.listarProductos();
        for (Producto p : productos) {
            System.out.println(p);
        }

        Producto productoActualizar = productoDAO.buscarProductoPorId(1);
        if (productoActualizar != null) {
            productoActualizar.setPrecio(4800.00);
            productoActualizar.setStock(30);
            System.out.println("Actualizado: " + productoDAO.actualizarProducto(productoActualizar));
        }

        System.out.println("Eliminado: " + productoDAO.eliminarProducto(1));
    }
}
