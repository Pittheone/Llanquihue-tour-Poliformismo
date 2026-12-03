/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author user
 */
public class PaseoChori extends ServicioTuristico {
    private String tipoLancha;

    public PaseoChori(String tipoLancha) {
        this.tipoLancha = tipoLancha;
    }

    public PaseoChori(String nombre, double duracionHoras,String tipoLancha) {
        super(nombre, duracionHoras);
        this.tipoLancha = tipoLancha;
    }

    public String getTipoLancha() {
        return tipoLancha;
    }

    public void setTipoLancha(String tipoLancha) {
        this.tipoLancha = tipoLancha;
    }
    
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println(" | Tipo: Paseo Lacustre | Embarcación: " + tipoLancha);
    }
}
