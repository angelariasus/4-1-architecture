package com.sistema.service;

import com.sistema.data.ProductoDAO;
import com.sistema.model.Producto;

import java.util.List;

public class ProductoService {
    private final ProductoDAO productoDAO = new ProductoDAO();

    public void registrarProducto(Producto producto) {
        productoDAO.insertar(producto);
    }

    public Producto buscarProducto(int id) {
        return productoDAO.buscarPorId(id);
    }

    public List<Producto> listarProductos() {
        return productoDAO.listarTodos();
    }

    public void actualizarStock(int idProducto, int nuevoStock) {
        productoDAO.actualizarStock(idProducto, nuevoStock);
    }

    public void eliminarProducto(int id) {
        productoDAO.eliminar(id);
    }
}

