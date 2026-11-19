
package consesionario;

import java.util.Scanner;

public class Autobus extends Unidad {

    Scanner teclado;
    private String numeroSitio;
    private String ruta;
    private int numPasajeros;

    Autobus() {

        this.teclado = new Scanner(System.in);

    }

    public Autobus(String placa, String marca, String modelo, String ruta, String numeroSitio, int numPasajeros) {
        super(placa, marca, modelo, "Autobús");
        this.ruta = ruta;
        this.numeroSitio = numeroSitio;
        this.numPasajeros = numPasajeros;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Numero de Sitio: " + numeroSitio);
        System.out.println("Ruta Asignada: " + ruta);
        System.out.println("Capacidad de Pasajeros: " + numPasajeros);
    }
}
