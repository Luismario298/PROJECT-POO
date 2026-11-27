
package Seguros_Riviera;

public class Poliza {
    private String numeroPoliza;
    private String vigencia; 
    private String tipoCobertura;
    private double monto;
    private Unidad unidad;
    private Persona propietario;

    // Constructor 1: Vacío
    public Poliza() {
        this.numeroPoliza = "SIN-NUMERO";
        this.vigencia = "No definida";
        this.tipoCobertura = "No definida";
        this.monto = 0.0;
    }

    // Constructor 2: Sobrecargado básico
    public Poliza(String vigencia, double monto) {
        this.numeroPoliza = "POL-" + (int)(Math.random() * 9000 + 1000);
        this.vigencia = vigencia;
        this.tipoCobertura = "Golpe a terceros";
        this.monto = monto;
    }

    // Constructor 3: Completo
    public Poliza(String numeroPoliza, String vigencia, String tipoCobertura, double monto, Unidad unidad, Persona propietario) {
        this.numeroPoliza = numeroPoliza;
        this.vigencia = vigencia;
        this.tipoCobertura = tipoCobertura;
        this.monto = monto;
        this.unidad = unidad;
        this.propietario = propietario;
    }

    public String getNumeroPoliza() { return numeroPoliza; }

    public void mostrarPoliza() {
        System.out.println("\n========================================");
        System.out.println("POLIZA DE SEGURO: " + numeroPoliza);
        System.out.println("Vigencia: " + vigencia + " | Cobertura: " + tipoCobertura + " | Monto: $" + monto);
        if (propietario != null) {
            propietario.mostrarDatos();
        } else {
            System.out.println("Dueno: No asignado");
        }
        if (unidad != null) {
            unidad.mostrarInfo();
        } else {
            System.out.println("Unidad: No asignada");
        }
        System.out.println("========================================");
    }
}