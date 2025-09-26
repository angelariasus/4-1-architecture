package com.sistema.model;
import lombok.Data;
import java.util.Date;

@Data
public class Pedido {
    private int id;
    private int idUsuario;
    private Date fecha;
    private double total;
    private double montoPagado;
    private String estado;
}


