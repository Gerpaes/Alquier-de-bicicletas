/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.alquiler_bicicletas;

/**
 *
 * @author perut
 */
public class Alquiler {

    
    private Bicicleta bicicleta;
    
    private int horas;
    
    private double precio;

    public Alquiler(Bicicleta bicicleta, int horas, double precio) {
        this.bicicleta = bicicleta;
        this.horas = horas;
        this.precio = precio;
    }

    /**
     * Get the value of precio
     *
     * @return the value of precio
     */
    public double getPrecio() {
        return precio;
    }

    /**
     * Set the value of precio
     *
     * @param precio new value of precio
     */
    public void setPrecio(double precio) {
        this.precio = precio;
    }


    /**
     * Get the value of horas
     *
     * @return the value of horas
     */
    public int getHoras() {
        return horas;
    }

    /**
     * Set the value of horas
     *
     * @param horas new value of horas
     */
    public void setHoras(int horas) {
        this.horas = horas;
    }


    /**
     * Get the value of bicicleta
     *
     * @return the value of bicicleta
     */
    public Bicicleta getBicicleta() {
        return bicicleta;
    }

    /**
     * Set the value of bicicleta
     *
     * @param bicicleta new value of bicicleta
     */
    public void setBicicleta(Bicicleta bicicleta) {
        this.bicicleta = bicicleta;
    }

    @Override
    public String toString() {
        return "Alquiler{" + "bicicleta=" + bicicleta + ", horas=" + horas + ", precio=" + precio + '}';
    }
}
