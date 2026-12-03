/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data;
import model.ExcursionCultural;
import model.PaseoChori;
import model.RutaRicas;
import model.ServicioTuristico;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author user
 */
public class GestorServicios {
    private List<ServicioTuristico> listaServicios; //Defino Lista

    public GestorServicios() {
        this.listaServicios = new ArrayList<>(); //Inicializo lista
        cargarServiciosIniciales(); //Esta lista la voy a cargar con este método que está
    }
    
    private void cargarServiciosIniciales() {
    //Agrega objetos a la lista.
        listaServicios.add(new RutaRicas("Sabores de Gordon Ramsay", 2.5, 2));
        
        listaServicios.add(new RutaRicas("Ruta Restourantes Japoneses", 8.0, 6));
       
        listaServicios.add(new PaseoChori("Paseo Chori Lagos Los Reyes", 5.0, "Lancha Con Cohetes"));
        
        listaServicios.add(new PaseoChori("Paseo Chori Extremo en Playas de Concon", 6.5, "Lancha con Nitro"));

        listaServicios.add(new ExcursionCultural("Palacios Mapuches", 4.0, "Palacio de Galvarino"));
        
        listaServicios.add(new ExcursionCultural("Castillo de Hyrule", 5.0, "Camaras de la Princesa Zelda"));
    }  
    public List<ServicioTuristico> getListaServicios() {
       return listaServicios;
    }
   public void mostrarTodosLosServicios() {

        System.out.println("========================================================================================================");
        System.out.println("                   LLANQUIHUE TOUR - CATÁLOGO DINÁMICO DE SERVICIOS                          ");
        System.out.println("========================================================================================================\n");

        for (ServicioTuristico servicio : listaServicios) {
            servicio.mostrarInformacion();
        }
        System.out.println("\n========================================================================================================");
        
    }       
        
}
