
package Seguros_Riviera;
public class Camioneta extends Unidad {
    private double capacidadCargaToneladas;

    public Camioneta(String placa, String marca, String modelo, double capacidadCargaToneladas) {
        super(placa, marca, modelo, "Camioneta");
        this.capacidadCargaToneladas = capacidadCargaToneladas;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("  -> Capacidad de Carga: " + capacidadCargaToneladas + " Toneladas");
    }
}