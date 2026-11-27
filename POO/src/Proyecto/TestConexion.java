package Proyecto;

import java.sql.Connection;

public class TestConexion {

    public static void main(String[] args) {
        Connection conn = ConexionBD.getConexion();
        if (conn != null) {
            System.out.println("Prueba superada: El proyecto Java esta conectado a MySQL.");
            ConexionBD.cerrarConexion();
        } else {
            System.out.println("Prueba fallida: Revise las credenciales o el servicio de MySQL.");
        }
    }
}
