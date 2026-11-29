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
public class Partida {
    private String torre;
    private String nombre;
    private double peso;
    private double porcentaje;
    private String dniIngeniero;
    private LocalDate fechaRegistro;

    public Partida(String torre, String nombre, double peso) {
        this.torre = torre;
        this.nombre = nombre;
        this.peso = peso;
        this.porcentaje = 0;
        this.dniIngeniero = "";
        
        
    }

    public String getTorre() {
        return torre;
    }

    public void setTorre(String torre) {
        this.torre = torre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getPorcentaje() {
        return porcentaje;
    }

    public void setPorcentaje(double porcentaje) {
        this.porcentaje = porcentaje;
    }

    public String getDniIngeniero() {
        return dniIngeniero;
    }

    public void setDniIngeniero(String dniIngeniero) {
        this.dniIngeniero = dniIngeniero;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
    
    
    
}
