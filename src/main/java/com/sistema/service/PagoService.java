package com.sistema.service;

import com.sistema.data.PedidoDAO;
import com.sistema.model.Pedido;

public class PagoService {
    private final PedidoDAO pedidoDAO = new PedidoDAO();

    public boolean registrarPago(int idPedido, double monto) {
        Pedido pedido = pedidoDAO.buscarPorId(idPedido);

        if (pedido == null) {
            System.out.println("Pedido no encontrado");
            return false;
        }

        double saldoPendiente = pedido.getTotal() - pedido.getMontoPagado();
        if (monto > saldoPendiente) {
            System.out.println("El monto excede el saldo pendiente");
            return false;
        }

        pedido.setMontoPagado(pedido.getMontoPagado() + monto);

        if (pedido.getMontoPagado() >= pedido.getTotal()) {
            pedido.setEstado("Pagado");
        } else {
            pedido.setEstado("Pendiente");
        }

        pedidoDAO.actualizar(pedido);
        System.out.println("Pago registrado con éxito");
        return true;
    }
}

