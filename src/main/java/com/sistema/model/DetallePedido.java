package com.sistema.model;
import lombok.Data;

@Data
public class DetallePedido {
    private int id;
    private int idPedido;
    private int idProducto;
    private int cantidad;
    private double subtotal;
}

