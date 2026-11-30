package Proyecto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VehiculoDAO {

    public boolean agregar(Vehiculo v) {
        String sql = "INSERT INTO vehiculos (id_cliente, id_modelo, id_usuario, anio, placa, numero_serie_vin, activo) " +
                     "VALUES (?, ?, 1, ?, ?, ?, 1)";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, v.getIdCliente());
            ps.setInt(2, v.getIdModelo());
            ps.setInt(3, v.getAnio());
            ps.setString(4, v.getPlaca());
            ps.setString(5, v.getNumeroSerieVin());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error agregar vehiculo: " + e.getMessage());
            return false;
        }
    }

    public List<Vehiculo> listar() {
        List<Vehiculo> lista = new ArrayList<>();
        String sql = "SELECT * FROM vehiculos WHERE activo = 1 ORDER BY id_vehiculo DESC";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Vehiculo(
                    rs.getInt("id_vehiculo"),
                    rs.getInt("id_cliente"),
                    rs.getInt("id_modelo"),
                    rs.getInt("anio"),
                    rs.getString("placa"),
                    rs.getString("numero_serie_vin")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error listar vehiculos: " + e.getMessage());
        }
        return lista;
    }

    public boolean modificar(Vehiculo v) {
        String sql = "UPDATE vehiculos SET id_cliente=?, id_modelo=?, anio=?, placa=?, numero_serie_vin=? " +
                     "WHERE id_vehiculo=? AND activo=1";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, v.getIdCliente());
            ps.setInt(2, v.getIdModelo());
            ps.setInt(3, v.getAnio());
            ps.setString(4, v.getPlaca());
            ps.setString(5, v.getNumeroSerieVin());
            ps.setInt(6, v.getIdVehiculo());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error modificar vehiculo: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int idVehiculo) {
        String sql = "UPDATE vehiculos SET activo = 0 WHERE id_vehiculo = ?";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idVehiculo);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error eliminar vehiculo: " + e.getMessage());
            return false;
        }
    }
}