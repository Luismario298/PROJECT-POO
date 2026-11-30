package Proyecto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PolizaDAO {

    public boolean agregar(Poliza p) {
        if (!p.getFechaVencimiento().after(p.getFechaInicio())) {
            System.out.println("La fecha de vencimiento debe ser mayor a la de inicio.");
            return false;
        }
        String sql = "INSERT INTO polizas (numero_poliza, id_cliente, id_vehiculo, id_aseguradora, id_cobertura, id_usuario, fecha_inicio, fecha_vencimiento, prima_total, estado, activo) " +
                     "VALUES (?, ?, ?, ?, ?, 1, ?, ?, ?, ?, 1)";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getNumeroPoliza());
            ps.setInt(2, p.getIdCliente());
            ps.setInt(3, p.getIdVehiculo());
            ps.setInt(4, p.getIdAseguradora());
            ps.setInt(5, p.getIdCobertura());
            ps.setDate(6, p.getFechaInicio());
            ps.setDate(7, p.getFechaVencimiento());
            ps.setBigDecimal(8, p.getPrimaTotal());
            ps.setString(9, p.getEstado());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error agregar poliza: " + e.getMessage());
            return false;
        }
    }

    public List<Poliza> listar() {
        List<Poliza> lista = new ArrayList<>();
        String sql = "SELECT * FROM polizas WHERE activo = 1 ORDER BY id_poliza DESC";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Poliza(
                    rs.getInt("id_poliza"),
                    rs.getString("numero_poliza"),
                    rs.getInt("id_cliente"),
                    rs.getInt("id_vehiculo"),
                    rs.getInt("id_aseguradora"),
                    rs.getInt("id_cobertura"),
                    rs.getDate("fecha_inicio"),
                    rs.getDate("fecha_vencimiento"),
                    rs.getBigDecimal("prima_total"),
                    rs.getString("estado")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error listar polizas: " + e.getMessage());
        }
        return lista;
    }

    public boolean modificar(Poliza p) {
        if (!p.getFechaVencimiento().after(p.getFechaInicio())) {
            System.out.println("La fecha de vencimiento debe ser mayor a la de inicio.");
            return false;
        }
        String sql = "UPDATE polizas SET numero_poliza=?, id_cliente=?, id_vehiculo=?, id_aseguradora=?, id_cobertura=?, fecha_inicio=?, fecha_vencimiento=?, prima_total=?, estado=? " +
                     "WHERE id_poliza=? AND activo=1";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getNumeroPoliza());
            ps.setInt(2, p.getIdCliente());
            ps.setInt(3, p.getIdVehiculo());
            ps.setInt(4, p.getIdAseguradora());
            ps.setInt(5, p.getIdCobertura());
            ps.setDate(6, p.getFechaInicio());
            ps.setDate(7, p.getFechaVencimiento());
            ps.setBigDecimal(8, p.getPrimaTotal());
            ps.setString(9, p.getEstado());
            ps.setInt(10, p.getIdPoliza());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error modificar poliza: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int idPoliza) {
        String sql = "UPDATE polizas SET activo = 0, estado = 'Cancelada' WHERE id_poliza = ?";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idPoliza);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error eliminar poliza: " + e.getMessage());
            return false;
        }
    }
}