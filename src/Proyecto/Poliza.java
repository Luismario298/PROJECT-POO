package Proyecto;

import java.math.BigDecimal;
import java.sql.Date;

public class Poliza {
    private int idPoliza;
    private String numeroPoliza;
    private int idCliente;
    private int idVehiculo;
    private int idAseguradora;
    private int idCobertura;
    private Date fechaInicio;
    private Date fechaVencimiento;
    private BigDecimal primaTotal;
    private String estado;

    public Poliza() {}

    public Poliza(int idPoliza, String numeroPoliza, int idCliente, int idVehiculo,
                  int idAseguradora, int idCobertura, Date fechaInicio,
                  Date fechaVencimiento, BigDecimal primaTotal, String estado) {
        this.idPoliza = idPoliza;
        this.numeroPoliza = numeroPoliza;
        this.idCliente = idCliente;
        this.idVehiculo = idVehiculo;
        this.idAseguradora = idAseguradora;
        this.idCobertura = idCobertura;
        this.fechaInicio = fechaInicio;
        this.fechaVencimiento = fechaVencimiento;
        this.primaTotal = primaTotal;
        this.estado = estado;
    }

    public int getIdPoliza() { return idPoliza; }
    public void setIdPoliza(int idPoliza) { this.idPoliza = idPoliza; }

    public String getNumeroPoliza() { return numeroPoliza; }
    public void setNumeroPoliza(String numeroPoliza) { this.numeroPoliza = numeroPoliza; }

    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }

    public int getIdVehiculo() { return idVehiculo; }
    public void setIdVehiculo(int idVehiculo) { this.idVehiculo = idVehiculo; }

    public int getIdAseguradora() { return idAseguradora; }
    public void setIdAseguradora(int idAseguradora) { this.idAseguradora = idAseguradora; }

    public int getIdCobertura() { return idCobertura; }
    public void setIdCobertura(int idCobertura) { this.idCobertura = idCobertura; }

    public Date getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(Date fechaInicio) { this.fechaInicio = fechaInicio; }

    public Date getFechaVencimiento() { return fechaVencimiento; }
    public void setFechaVencimiento(Date fechaVencimiento) { this.fechaVencimiento = fechaVencimiento; }

    public BigDecimal getPrimaTotal() { return primaTotal; }
    public void setPrimaTotal(BigDecimal primaTotal) { this.primaTotal = primaTotal; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}