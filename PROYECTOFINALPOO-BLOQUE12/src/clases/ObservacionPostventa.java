/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

import java.time.LocalDate;

/**
 *
 * @author Antonio
 */
public class ObservacionPostventa {
    private int numero;
    private int numeroContrato;
    private String codigoUnidad;
    private String descripcion;
    private LocalDate fechaRegistro;
    private boolean cerrada;
    private LocalDate fechaCierre;
    private String dniIngeniero;

    public ObservacionPostventa(int numero, int numeroContrato, String codigoUnidad, String descripcion, LocalDate fechaRegistro, String dniIngeniero) {
        this.numero = numero;
        this.numeroContrato = numeroContrato;
        this.codigoUnidad = codigoUnidad;
        this.descripcion = descripcion;
        this.fechaRegistro = fechaRegistro;
        this.dniIngeniero = dniIngeniero;
        this.cerrada = false;
    }

    public int getNumero() {
        return numero;
    }

    public int getNumeroContrato() {
        return numeroContrato;
    }

    public String getCodigoUnidad() {
        return codigoUnidad;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public boolean isCerrada() {
        return cerrada;
    }

    public LocalDate getFechaCierre() {
        return fechaCierre;
    }

    public String getDniIngeniero() {
        return dniIngeniero;
    }

    public void cerrar(LocalDate fecha){
        cerrada = true;
        fechaCierre = fecha;
    }
    
    
}
