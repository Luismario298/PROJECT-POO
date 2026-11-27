
package Seguros_Riviera;

public class Taxi extends Unidad {
    private int numLicenciaTaxi;

    public Taxi(String placa, String marca, String modelo, int numLicenciaTaxi) {
        super(placa, marca, modelo, "Taxi");
        this.numLicenciaTaxi = numLicenciaTaxi;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("  -> Licencia de Taxi: " + numLicenciaTaxi);
    }
}