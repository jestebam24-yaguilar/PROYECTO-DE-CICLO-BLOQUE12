/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion;

import clases.ObservacionPostventa;
import java.time.LocalDate;

/**
 *
 * @author Antonio
 */
public class GestionPostventa {
    private ObservacionPostventa[] observaciones;
    private int totalObservaciones;
    private int siguienteNumero;

    public GestionPostventa() {
        observaciones = new ObservacionPostventa[100];
        totalObservaciones = 0;
        siguienteNumero = 1;
    }
    
    public ObservacionPostventa registrar(int numeroContrato, String codigoUnidad, String descripcion,
            LocalDate fecha, String dniIngeniero){
        if(totalObservaciones == observaciones.length){
            return null;
        }
        ObservacionPostventa observacion = new ObservacionPostventa(siguienteNumero, numeroContrato,
                codigoUnidad, descripcion, fecha, dniIngeniero);
        observaciones[totalObservaciones] = observacion;
        totalObservaciones++;
        siguienteNumero++;
        return observacion;
    }
    
    public ObservacionPostventa buscar(int numero){
        for (int i = 0; i < totalObservaciones; i++) {
            if(observaciones[i].getNumero() == numero){
                return observaciones[i];
            }
        }
        return null;
    }
    
    public boolean cerrar(int numero, LocalDate fecha){
        ObservacionPostventa observacion = buscar(numero);
        if(observacion == null || observacion.isCerrada()){
            return false;
        }
        observacion.cerrar(fecha);
        return true;
    }

    public ObservacionPostventa[] obtenerObservaciones() {
        return observaciones;
    }

    public int obtenerTotalObservaciones() {
        return totalObservaciones;
    }
}
