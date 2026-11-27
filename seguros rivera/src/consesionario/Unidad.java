
package consesionario;

import java.util.Scanner;

public abstract class Unidad {

    Scanner teclado;
    protected String placa;
    protected String marca;
    protected String modelo;
    protected String tipo;

    Unidad() {
        this.teclado = new Scanner(System.in);
    }

    public Unidad(String placa, String marca, String modelo, String tipo) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.tipo = tipo;
    }

    public String getPlaca() {
        return placa;
    }

    public void mostrarInfo() {
        System.out.println("Tipo: " + tipo + " | Placa: " + placa + " | Marca: " + marca + " | Modelo: " + modelo);
    }
}
