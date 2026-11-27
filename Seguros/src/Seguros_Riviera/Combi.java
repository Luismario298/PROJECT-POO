
package Seguros_Riviera;

public class Combi extends Unidad {
    private String ruta;

    public Combi(String placa, String marca, String modelo, String ruta) {
        super(placa, marca, modelo, "Combi");
        this.ruta = ruta;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("  -> Ruta asignada: " + ruta);
    }
}