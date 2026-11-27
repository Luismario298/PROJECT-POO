package consesionario;

import java.util.Scanner;

public class Poliza {

    Scanner teclado;
    private int numeroPoliza;
    private String vigencia;
    private String cobertura;
    private double monto;
    private Unidad unidad;
    private Persona propietario;

    Poliza() {
        this.teclado = new Scanner(System.in);
        this.numeroPoliza = 0;
        this.vigencia = "Sin definir";
        this.cobertura = "Sin definir";
        this.monto = 0.0;
    }

    public Poliza(String vigencia, double monto) {
        this.vigencia = vigencia;
        this.monto = monto;
    }

    public Poliza(int numeroPoliza, String vigencia, String cobertura, double monto, Persona propietario, Unidad unidad) {
        this.numeroPoliza = numeroPoliza;
        this.vigencia = vigencia;
        this.cobertura = cobertura;
        this.monto = monto;
        this.propietario = propietario;
        this.unidad = unidad;
    }

    public void mostrarPoliza() {
        System.out.println(" POLIZA DE SEGURO:" + numeroPoliza);
        System.out.println("Vigencia: " + vigencia + " | Cobertura: " + cobertura + " | Monto: $" + monto);
        propietario.mostrarDatos();
        unidad.mostrarInfo();
    }

}
