/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

import java.time.LocalDate;

/**
 *
 * @author Cueto
 */
public class Proyecto {
 private String codigo;
    private String nombre;
    private String direccion;
    private String distrito;
    private int cantidadTorres;
    private int cantidadPisos;
    private LocalDate fechaEntrega;
    private Partida[] partidas;
    private int totalPartidas;

    public Proyecto(String codigo, String nombre, String direccion, String distrito,
            int cantidadTorres, int cantidadPisos, LocalDate fechaEntrega) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.direccion = direccion;
        this.distrito = distrito;
        this.cantidadTorres = cantidadTorres;
        this.cantidadPisos = cantidadPisos;
        this.fechaEntrega = fechaEntrega;
        
        //Cada torre tiene 4 partidas: estructuras, albanileria, instalaciones y acabados
        partidas = new Partida[cantidadTorres * 4];
        totalPartidas = 0;
        crearPartidas();
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getDistrito() {
        return distrito;
    }

    public void setDistrito(String distrito) {
        this.distrito = distrito;
    }

    public int getCantidadTorres() {
        return cantidadTorres;
    }

    public int getCantidadPisos() {
        return cantidadPisos;
    }

    public void setCantidadPisos(int cantidadPisos) {
        this.cantidadPisos = cantidadPisos;
    }

    public LocalDate getFechaEntrega() {
        return fechaEntrega;
    }

    public void setFechaEntrega(LocalDate fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }
    
    //Las torres se llaman A, B, C... segun su posicion
    public String nombreTorre(int indice){
        return String.valueOf((char) ('A' + indice));
    }
    
    public boolean existeTorre(String torre){
        for (int i = 0; i < cantidadTorres; i++) {
            if(nombreTorre(i).equalsIgnoreCase(torre)){
                return true;
            }
        }
        return false;
    }
    
    private void crearPartidas(){
        for (int i = 0; i < cantidadTorres; i++) {
            String torre = nombreTorre(i);
            partidas[totalPartidas++] = new Partida(torre, "Estructuras", 40);
            partidas[totalPartidas++] = new Partida(torre, "Albanileria", 25);
            partidas[totalPartidas++] = new Partida(torre, "Instalaciones", 20);
            partidas[totalPartidas++] = new Partida(torre, "Acabados", 15);
        }
    }
    
    public Partida buscarPartida(String torre, String nombrePartida){
        for (int i = 0; i < totalPartidas; i++) {
            if(partidas[i].getTorre().equalsIgnoreCase(torre)
                    && partidas[i].getNombre().equalsIgnoreCase(nombrePartida)){
                return partidas[i];
            }
        }
        return null;
    }
    
    public boolean registrarAvance(String torre, String nombrePartida, double porcentaje,
            String dniIngeniero, LocalDate fecha){
        if(porcentaje < 0 || porcentaje > 100){
            return false;
        }
        Partida partida = buscarPartida(torre, nombrePartida);
        if(partida == null){
            return false;
        }
        //El avance de obra no puede retroceder
        if(porcentaje < partida.getPorcentaje()){
            return false;
        }
        partida.setPorcentaje(porcentaje);
        partida.setDniIngeniero(dniIngeniero);
        partida.setFechaRegistro(fecha);
        return true;
    }
    
    //Avance ponderado: cada partida aporta segun su peso
    public double calcularAvanceTorre(String torre){
        double avance = 0;
        for (int i = 0; i < totalPartidas; i++) {
            if(partidas[i].getTorre().equalsIgnoreCase(torre)){
                avance = avance + partidas[i].getPeso() * partidas[i].getPorcentaje() / 100;
            }
        }
        return avance;
    }
    
    public double calcularAvanceProyecto(){
        double suma = 0;
        for (int i = 0; i < cantidadTorres; i++) {
            suma = suma + calcularAvanceTorre(nombreTorre(i));
        }
        return suma / cantidadTorres;
    }

    public Partida[] obtenerPartidas() {
        return partidas;
    }

    public int obtenerTotalPartidas() {
        return totalPartidas;
    }
    
}
