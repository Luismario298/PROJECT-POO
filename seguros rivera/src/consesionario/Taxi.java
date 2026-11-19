
package consesionario;

import java.util.Scanner;

class Taxi extends Unidad {

    Scanner teclado;
    private String numeroSitio;
    private String ruta;
    private int numPasajeros;

    Taxi() {
        this.teclado = new Scanner(System.in);
    }

    public Taxi(String placa, String marca, String modelo, String ruta, String numeroSitio, int numPasajeros) {
        super(placa, marca, modelo, "Taxi");
        this.numeroSitio = numeroSitio;
        this.ruta = ruta;
        this.numPasajeros = numPasajeros;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Número de Sitio: " + numeroSitio);
        System.out.println("Ruta Asignada: " + ruta);
        System.out.println("Capacidad de Pasajeros: " + numPasajeros);
    }

}
