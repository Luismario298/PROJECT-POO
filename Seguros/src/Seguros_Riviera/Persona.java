
package Seguros_Riviera;

public class Persona {
    private String nombre;
    private String rfc;
    private String telefono;

    public Persona(String nombre, String rfc, String telefono) {
        this.nombre = nombre;
        this.rfc = rfc;
        this.telefono = telefono;
    }

    public String getNombre() { return nombre; }
    public String getRfc() { return rfc; }
    public String getTelefono() { return telefono; }

    public void mostrarDatos() {
        System.out.println("Dueno: " + nombre + " | RFC: " + rfc + " | Telefono: " + telefono);
    }
}
