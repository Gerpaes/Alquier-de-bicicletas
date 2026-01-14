/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.alquiler_bicicletas;

/**
 *
 * @author perut
 */
public class Bicicleta {
    
    private String id;
    private String tipo;
    private boolean disponible;

    public Bicicleta(String id, String tipo, boolean disponible) {
        this.id = id;
        this.tipo = tipo;
        this.disponible = disponible;
    }


    /**
     * Get the value of disponible
     *
     * @return the value of disponible
     */
    public boolean isDisponible() {
        return disponible;
    }

    /**
     * Set the value of disponible
     *
     * @param disponible new value of disponible
     */
    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }


    /**
     * Get the value of tipo
     *
     * @return the value of tipo
     */
    public String getTipo() {
        return tipo;
    }

    /**
     * Set the value of tipo
     *
     * @param tipo new value of tipo
     */
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    /**
     * Get the value of id
     *
     * @return the value of id
     */
    public String getId() {
        return id;
    }

    /**
     * Set the value of id
     *
     * @param id new value of id
     */
    public void setId(String id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Bicicleta{" + "id=" + id + ", tipo=" + tipo + ", disponible=" + disponible + '}';
    }

}
