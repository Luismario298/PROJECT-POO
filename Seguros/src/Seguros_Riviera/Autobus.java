
package Seguros_Riviera;

public class Autobus extends Unidad {
    private int capacidadPasajeros;

    public Autobus(String placa, String marca, String modelo, int capacidadPasajeros) {
        super(placa, marca, modelo, "Autobús");
        this.capacidadPasajeros = capacidadPasajeros;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("  -> Capacidad de Pasajeros: " + capacidadPasajeros);
    }
}