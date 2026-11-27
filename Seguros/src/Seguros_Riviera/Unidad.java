
package Seguros_Riviera;

public class Unidad {
    private String placa;
    private String marca;
    private String modelo;
    private String tipo;

    public Unidad(String placa, String marca, String modelo, String tipo) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.tipo = tipo;
    }

    public String getPlaca() { return placa; }
    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public String getTipo() { return tipo; }

    public void mostrarInfo() {
        System.out.println("Tipo: " + tipo + " | Placa: " + placa + " | Marca: " + marca + " | Modelo: " + modelo);
    }
}