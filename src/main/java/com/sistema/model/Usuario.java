package com.sistema.model;
import lombok.Data;

@Data
public class Usuario {
    private int id;
    private String nombre;
    private String correo;
    private String password;
}
