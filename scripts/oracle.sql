CREATE TABLE usuario (
    id NUMBER(6) PRIMARY KEY,
    nombre VARCHAR2(100) NOT NULL,
    correo VARCHAR2(100) UNIQUE NOT NULL,
    password VARCHAR2(100) NOT NULL
);

CREATE TABLE producto (
    id NUMBER(6) PRIMARY KEY,
    nombre VARCHAR2(100) NOT NULL,
    precio NUMBER(10,2) NOT NULL,
    stock NUMBER(6) DEFAULT 0
);

CREATE TABLE pedido (
    id NUMBER(6) PRIMARY KEY,
    id_usuario NUMBER(6) NOT NULL,
    fecha DATE DEFAULT SYSDATE,
    total NUMBER(10,2) DEFAULT 0,
    monto_pagado NUMBER(10,2) DEFAULT 0,
    estado VARCHAR2(20) DEFAULT 'Pendiente',

    CONSTRAINT fk_pedido_usuario
        FOREIGN KEY (id_usuario) REFERENCES usuario(id)
);

CREATE TABLE detalle_pedido (
    id NUMBER(6) PRIMARY KEY,
    id_pedido NUMBER(6) NOT NULL,
    id_producto NUMBER(6) NOT NULL,
    cantidad NUMBER(6) NOT NULL,
    subtotal NUMBER(10,2) NOT NULL,

    CONSTRAINT fk_detalle_pedido
        FOREIGN KEY (id_pedido) REFERENCES pedido(id) ON DELETE CASCADE,
    CONSTRAINT fk_detalle_producto
        FOREIGN KEY (id_producto) REFERENCES producto(id)
);

CREATE SEQUENCE seq_usuario START WITH 1 INCREMENT BY 1;
CREATE SEQUENCE seq_producto START WITH 1 INCREMENT BY 1;
CREATE SEQUENCE seq_pedido START WITH 1 INCREMENT BY 1;
CREATE SEQUENCE seq_detalle_pedido START WITH 1 INCREMENT BY 1;

CREATE OR REPLACE TRIGGER trg_usuario_pk
BEFORE INSERT ON usuario
FOR EACH ROW
BEGIN
    SELECT seq_usuario.NEXTVAL INTO :new.id FROM dual;
END;
/

CREATE OR REPLACE TRIGGER trg_producto_pk
BEFORE INSERT ON producto
FOR EACH ROW
BEGIN
    SELECT seq_producto.NEXTVAL INTO :new.id FROM dual;
END;
/

CREATE OR REPLACE TRIGGER trg_pedido_pk
BEFORE INSERT ON pedido
FOR EACH ROW
BEGIN
    SELECT seq_pedido.NEXTVAL INTO :new.id FROM dual;
END;
/

CREATE OR REPLACE TRIGGER trg_detalle_pedido_pk
BEFORE INSERT ON detalle_pedido
FOR EACH ROW
BEGIN
    SELECT seq_detalle_pedido.NEXTVAL INTO :new.id FROM dual;
END;
/