/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.alquiler_bicicletas;

import java.util.ArrayList;

/**
 *
 * @author perut
 */
public class Cliente {

    private String nombre;
    
    private String dni;
    
    private ArrayList<Alquiler> alquileres = new ArrayList<>();

    public ArrayList<Alquiler> getAlquileres() {
        return alquileres;
    }

    public Cliente(String nombre, String dni) {
        this.nombre = nombre;
        this.dni = dni;
        this.alquileres = alquileres;
    }

    public void setAlquileres(ArrayList<Alquiler> alquileres) {
        this.alquileres = alquileres;
    }

    /**
     * Get the value of dni
     *
     * @return the value of dni
     */
    public String getDni() {
        return dni;
    }

    /**
     * Set the value of dni
     *
     * @param dni new value of dni
     */
    public void setDni(String dni) {
        this.dni = dni;
    }


    /**
     * Get the value of nombre
     *
     * @return the value of nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Set the value of nombre
     *
     * @param nombre new value of nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "Cliente: " + nombre + " " + dni + " " + alquileres ;
    }

    
}
