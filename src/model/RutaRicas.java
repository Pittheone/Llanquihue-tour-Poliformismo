/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author user
 */
public class RutaRicas extends ServicioTuristico {
   private int numeroDeParadas;

    public RutaRicas(int numeroDeParadas) {
        this.numeroDeParadas = numeroDeParadas;
    }

    public RutaRicas(String nombre, double duracionHoras,int numeroDeParadas) {
        super(nombre, duracionHoras);
        this.numeroDeParadas = numeroDeParadas;
    }
 @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println(" | Tipo: Ruta Ricas | Paradas para chuparse los dedos: " + numeroDeParadas);
    }  
}
