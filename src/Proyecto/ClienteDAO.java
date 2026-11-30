package Proyecto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    public boolean agregar(Cliente c) {
        String sql = "INSERT INTO clientes (id_usuario, nombre, apellido, tipo_cliente, telefono, correo, calle, numero_exterior, colonia, codigo_postal, activo) " +
                     "VALUES (1, ?, ?, 'Persona Física', ?, ?, ?, ?, ?, ?, 1)";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getNombre());
            ps.setString(2, c.getApellido());
            ps.setString(3, c.getTelefono());
            ps.setString(4, c.getCorreo());
            ps.setString(5, c.getCalle());
            ps.setString(6, c.getNumeroExterior());
            ps.setString(7, c.getColonia());
            ps.setString(8, c.getCodigoPostal());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error agregar cliente: " + e.getMessage());
            return false;
        }
    }

    public List<Cliente> listar() {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM clientes WHERE activo = 1 ORDER BY id_cliente DESC";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Cliente(
                    rs.getInt("id_cliente"),
                    rs.getString("nombre"),
                    rs.getString("apellido"),
                    rs.getString("telefono"),
                    rs.getString("correo"),
                    rs.getString("calle"),
                    rs.getString("numero_exterior"),
                    rs.getString("colonia"),
                    rs.getString("codigo_postal")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error listar clientes: " + e.getMessage());
        }
        return lista;
    }

    public boolean modificar(Cliente c) {
        String sql = "UPDATE clientes SET nombre=?, apellido=?, telefono=?, correo=?, calle=?, numero_exterior=?, colonia=?, codigo_postal=? " +
                     "WHERE id_cliente=? AND activo=1";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getNombre());
            ps.setString(2, c.getApellido());
            ps.setString(3, c.getTelefono());
            ps.setString(4, c.getCorreo());
            ps.setString(5, c.getCalle());
            ps.setString(6, c.getNumeroExterior());
            ps.setString(7, c.getColonia());
            ps.setString(8, c.getCodigoPostal());
            ps.setInt(9, c.getIdCliente());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error modificar cliente: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int idCliente) {
        String sql = "UPDATE clientes SET activo = 0 WHERE id_cliente = ?";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idCliente);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error eliminar cliente: " + e.getMessage());
            return false;
        }
    }
}