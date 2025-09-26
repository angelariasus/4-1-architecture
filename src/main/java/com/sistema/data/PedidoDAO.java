package com.sistema.data;

import com.sistema.model.Pedido;
import com.sistema.util.ConexionOracle;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PedidoDAO {

    public void insertar(Pedido pedido) {
        String sql = "INSERT INTO pedido (id, id_usuario, fecha, total, monto_pagado, estado) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexionOracle.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, pedido.getId());
            ps.setInt(2, pedido.getIdUsuario());
            ps.setDate(3, new java.sql.Date(pedido.getFecha().getTime()));
            ps.setDouble(4, pedido.getTotal());
            ps.setDouble(5, pedido.getMontoPagado());
            ps.setString(6, pedido.getEstado());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Pedido buscarPorId(int id) {
        String sql = "SELECT * FROM pedido WHERE id = ?";
        try (Connection conn = ConexionOracle.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Pedido p = new Pedido();
                p.setId(rs.getInt("id"));
                p.setIdUsuario(rs.getInt("id_usuario"));
                p.setFecha(rs.getDate("fecha"));
                p.setTotal(rs.getDouble("total"));
                p.setMontoPagado(rs.getDouble("monto_pagado"));
                p.setEstado(rs.getString("estado"));
                return p;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Pedido> listarTodos() {
        List<Pedido> lista = new ArrayList<>();
        String sql = "SELECT * FROM pedido ORDER BY fecha DESC";
        try (Connection conn = ConexionOracle.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Pedido p = new Pedido();
                p.setId(rs.getInt("id"));
                p.setIdUsuario(rs.getInt("id_usuario"));
                p.setFecha(rs.getDate("fecha"));
                p.setTotal(rs.getDouble("total"));
                p.setMontoPagado(rs.getDouble("monto_pagado"));
                p.setEstado(rs.getString("estado"));
                lista.add(p);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public void actualizar(Pedido pedido) {
        String sql = "UPDATE pedido SET id_usuario=?, fecha=?, total=?, monto_pagado=?, estado=? WHERE id=?";
        try (Connection conn = ConexionOracle.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, pedido.getIdUsuario());
            ps.setDate(2, new java.sql.Date(pedido.getFecha().getTime()));
            ps.setDouble(3, pedido.getTotal());
            ps.setDouble(4, pedido.getMontoPagado());
            ps.setString(5, pedido.getEstado());
            ps.setInt(6, pedido.getId());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void eliminar(int id) {
        String sql = "DELETE FROM pedido WHERE id=?";
        try (Connection conn = ConexionOracle.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
