package com.sistema.app;

import com.sistema.model.*;
import com.sistema.service.*;

import java.util.*;

public class Main {
    private static final Scanner sc = new Scanner(System.in);

    private static final UsuarioService usuarioService = new UsuarioService();
    private static final ProductoService productoService = new ProductoService();
    private static final PedidoService pedidoService = new PedidoService();
    private static final PagoService pagoService = new PagoService();

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = sc.nextInt();
            sc.nextLine(); 

            switch (opcion) {
                case 1:
                    menuUsuarios();
                    break;
                case 2:
                    menuProductos();
                    break;
                case 3:
                    menuPedidos();
                    break;
                case 4:
                    menuPagos();
                    break;
                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción inválida");
                    break;
            }
        } while (opcion != 0);
    }

    private static void mostrarMenu() {
        System.out.println("\n===== MENU PRINCIPAL =====");
        System.out.println("1. Gestionar Usuarios");
        System.out.println("2. Gestionar Productos");
        System.out.println("3. Gestionar Pedidos");
        System.out.println("4. Gestionar Pagos");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private static void menuUsuarios() {
        System.out.println("\n--- Gestión de Usuarios ---");
        System.out.println("1. Registrar usuario");
        System.out.println("2. Listar usuarios");
        System.out.println("3. Eliminar usuario");
        System.out.println("0. Volver");
        System.out.print("Opción: ");
        int op = sc.nextInt(); sc.nextLine();

        switch (op) {
            case 1:
                Usuario u = new Usuario();
                System.out.print("Nombre: ");
                u.setNombre(sc.nextLine());
                System.out.print("Correo: ");
                u.setCorreo(sc.nextLine());
                System.out.print("Password: ");
                u.setPassword(sc.nextLine());
                usuarioService.registrarUsuario(u);
                System.out.println("Usuario registrado");
                break;
            case 2:
                for (Usuario user : usuarioService.listarUsuarios()) {
                    System.out.println(user);
                }
                break;
            case 3:
                System.out.print("ID a eliminar: ");
                int id = sc.nextInt();
                usuarioService.eliminarUsuario(id);
                System.out.println("Usuario eliminado");
                break;
            case 0:
                break;
            default:
                System.out.println("Opción inválida");
        }
    }

    private static void menuProductos() {
        System.out.println("\n--- Gestión de Productos ---");
        System.out.println("1. Registrar producto");
        System.out.println("2. Listar productos");
        System.out.println("3. Actualizar stock");
        System.out.println("0. Volver");
        System.out.print("Opción: ");
        int op = sc.nextInt(); sc.nextLine();

        switch (op) {
            case 1:
                Producto p = new Producto();
                System.out.print("Nombre: ");
                p.setNombre(sc.nextLine());
                System.out.print("Precio: ");
                p.setPrecio(sc.nextDouble());
                System.out.print("Stock: ");
                p.setStock(sc.nextInt());
                productoService.registrarProducto(p);
                System.out.println("Producto registrado");
                break;
            case 2:
                for (Producto prod : productoService.listarProductos()) {
                    System.out.println(prod);
                }
                break;
            case 3:
                System.out.print("ID del producto: ");
                int id = sc.nextInt();
                System.out.print("Nuevo stock: ");
                int stock = sc.nextInt();
                productoService.actualizarStock(id, stock);
                System.out.println("Stock actualizado");
                break;
            case 0:
                break;
            default:
                System.out.println("Opción inválida");
        }
    }

    private static void menuPedidos() {
        System.out.println("\n--- Gestión de Pedidos ---");
        System.out.println("1. Registrar pedido");
        System.out.println("2. Listar pedidos");
        System.out.println("3. Ver detalles de un pedido");
        System.out.println("0. Volver");
        System.out.print("Opción: ");
        int op = sc.nextInt(); sc.nextLine();

        switch (op) {
            case 1:
                Pedido pedido = new Pedido();
                System.out.print("ID Usuario: ");
                pedido.setIdUsuario(sc.nextInt());
                pedido.setFecha(new Date());
                pedido.setMontoPagado(0);
                pedido.setEstado("Pendiente");

                List<DetallePedido> detalles = new ArrayList<>();
                double total = 0;
                char continuar;
                do {
                    DetallePedido d = new DetallePedido();
                    System.out.print("ID Producto: ");
                    d.setIdProducto(sc.nextInt());
                    System.out.print("Cantidad: ");
                    d.setCantidad(sc.nextInt());
                    System.out.print("Subtotal: ");
                    d.setSubtotal(sc.nextDouble());
                    detalles.add(d);
                    total += d.getSubtotal();

                    System.out.print("¿Agregar otro producto? (s/n): ");
                    continuar = sc.next().toLowerCase().charAt(0);
                } while (continuar == 's');

                pedido.setTotal(total);
                pedidoService.registrarPedido(pedido, detalles);
                System.out.println("Pedido registrado con total: " + total);
                break;
            case 2:
                for (Pedido ped : pedidoService.listarPedidos()) {
                    System.out.println(ped);
                }
                break;
            case 3:
                System.out.print("ID Pedido: ");
                int id = sc.nextInt();
                for (DetallePedido d : pedidoService.listarDetallesPorPedido(id)) {
                    System.out.println(d);
                }
                break;
            case 0:
                break;
            default:
                System.out.println("Opción inválida");
        }
    }

    private static void menuPagos() {
        System.out.println("\n--- Gestión de Pagos ---");
        System.out.println("1. Registrar pago");
        System.out.println("0. Volver");
        System.out.print("Opción: ");
        int op = sc.nextInt();

        switch (op) {
            case 1:
                System.out.print("ID Pedido: ");
                int idPedido = sc.nextInt();
                System.out.print("Monto a pagar: ");
                double monto = sc.nextDouble();
                pagoService.registrarPago(idPedido, monto);
                break;
            case 0:
                break;
            default:
                System.out.println("Opción inválida");
        }
    }
}