
package consesionario;

import java.util.Scanner;

 class Camioneta extends Unidad {

     Scanner teclado;
    private int numPasajeros;
    private double capacidadCarga;
    
    Camioneta(){
        this.teclado = new Scanner(System.in);
    }
    
    public Camioneta(String placa, String marca, String modelo, double capacidadCarga) {
        super(placa, marca, modelo, "Camioneta");
        this.capacidadCarga = capacidadCarga;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Capacidad de Carga: " + capacidadCarga + " kg");
    }
}
