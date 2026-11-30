package Proyecto;

public class Vehiculo {
    private int idVehiculo;
    private int idCliente;
    private int idModelo;
    private int anio;
    private String placa;
    private String numeroSerieVin;

    public Vehiculo() {}

    public Vehiculo(int idVehiculo, int idCliente, int idModelo, int anio, String placa, String numeroSerieVin) {
        this.idVehiculo = idVehiculo;
        this.idCliente = idCliente;
        this.idModelo = idModelo;
        this.anio = anio;
        this.placa = placa;
        this.numeroSerieVin = numeroSerieVin;
    }

    public int getIdVehiculo() { return idVehiculo; }
    public void setIdVehiculo(int idVehiculo) { this.idVehiculo = idVehiculo; }

    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }

    public int getIdModelo() { return idModelo; }
    public void setIdModelo(int idModelo) { this.idModelo = idModelo; }

    public int getAnio() { return anio; }
    public void setAnio(int anio) { this.anio = anio; }

    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }

    public String getNumeroSerieVin() { return numeroSerieVin; }
    public void setNumeroSerieVin(String numeroSerieVin) { this.numeroSerieVin = numeroSerieVin; }
}