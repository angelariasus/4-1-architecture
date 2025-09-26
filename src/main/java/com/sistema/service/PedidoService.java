package com.sistema.service;

import com.sistema.data.PedidoDAO;
import com.sistema.data.DetallePedidoDAO;
import com.sistema.model.Pedido;
import com.sistema.model.DetallePedido;

import java.util.List;

public class PedidoService {
    private final PedidoDAO pedidoDAO = new PedidoDAO();
    private final DetallePedidoDAO detallePedidoDAO = new DetallePedidoDAO();

    public void registrarPedido(Pedido pedido, List<DetallePedido> detalles) {
        pedidoDAO.insertar(pedido);
        for (DetallePedido d : detalles) {
            detallePedidoDAO.insertar(d);
        }
    }

    public Pedido buscarPedido(int id) {
        return pedidoDAO.buscarPorId(id);
    }

    public List<Pedido> listarPedidos() {
        return pedidoDAO.listarTodos();
    }

    public List<DetallePedido> listarDetallesPorPedido(int idPedido) {
        return detallePedidoDAO.listarPorPedido(idPedido);
    }

    public void eliminarPedido(int idPedido) {
        detallePedidoDAO.eliminarPorPedido(idPedido);
        pedidoDAO.eliminar(idPedido);
    }
}

