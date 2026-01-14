/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.alquiler_bicicletas;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author perut
 * Creacion de clase AlquilerBicicletas con parametros(empleado, cientes, bicicletas) cada una con sus getters y setters y tostring,
 * tambien se crea un metodo main: donde se ejetuda un menu con 6 opciones( Dar de alta una bicicleta, Registrar un cliente, 
 * Realizar alquiler, Mostrar datos de un cliente, Finalizar alquiler, salir del programa)
 * cada opción con su metodo.
 */
public class AlquilerBicicletas {

    private Empleado empleado;

    private static ArrayList<Cliente> clientes = new ArrayList<>();

    private static ArrayList<Bicicleta> bicicletas = new ArrayList<>();

    public ArrayList<Cliente> getClientes() {
        return clientes;
    }

    public void setClientes(ArrayList<Cliente> clientes) {
        this.clientes = clientes;
    }

    public ArrayList<Bicicleta> getBicicletas() {
        return bicicletas;
    }

    public void setBicicletas(ArrayList<Bicicleta> bicicletas) {
        this.bicicletas = bicicletas;
    }

    /**
     * Get the value of empleado
     *
     * @return the value of empleado
     */
    public Empleado getEmpleado() {
        return empleado;
    }

    /**
     * Set the value of empleado
     *
     * @param empleado new value of empleado
     */
    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }

    @Override
    public String toString() {
        return "AlquilerBicicletas{" + "empleado=" + empleado + ", clientes=" + clientes + ", bicicletas=" + bicicletas + '}';
    }

    public static void main(String[] args) {
        Scanner sca = new Scanner(System.in);
           bienvenida();
        int opc;

        do {
            opc = menu();
            switch (opc) {

                case 1:

                    altaBicicleta();

                    break;

                case 2:

                    registrarCliente();

                    break;

                case 3:

                    realizarAlquiler();

                    break;

                case 4:

                    mostrarCliente();

                    break;

                case 5:

                    finalizarAlquiler();

                    break;

                default:

                    throw new AssertionError();
            }

        } while (opc != 6);
    }
    
    //Metodo de Bienvenida con mensaje y creación del objeto empleado;
    public static void bienvenida(){
           Scanner sca = new Scanner(System.in);
        System.out.println("Bienvenido al Alquiler de bicicletas");
        System.out.println("Introduce tu Nombre");
        String nombre = sca.nextLine();
        System.out.println("Introduce tu Apellido");
        String apellido = sca.nextLine();

        Empleado empleado = new Empleado(nombre, apellido);

        System.out.println("Bienvenido/a " + empleado);
    }
    
    
   //Metodo para validar el menu que se ejecura en main;
    private static int menu() {
        Scanner sca = new Scanner(System.in);
        int opc;
     do{
        System.out.println("1 Dar de alta bicicleta");
        System.out.println("2 Registrar cliente");
        System.out.println("3 Realizar alquiler");
        System.out.println("4 Mostrar datos del ciente");
        System.out.println("5 Finalizar alquiler");
        System.out.println("6 salir");
        
         System.out.println("Seleccione una opción:");
        opc = sca.nextInt();

        if(opc  < 1 || opc > 6 ){
            System.out.println("Numero no valido, selecione un numero entre 1-6");
        }
     }while (opc  < 1 || opc > 6 );
     
        return opc;
    }
    
    
   //Metodo para dar de alta un objeto bici con sus parametros y agregado a una lista de bicicletas;
    private static void altaBicicleta() {
        Scanner sca = new Scanner(System.in);

        System.out.println("Dame el identificador de la bicicleta");
        String idbicicleta = sca.nextLine();
        
        System.out.println("Dime que tipo de biciclera es, urbana, montaña, electrica?");
        String tipo = sca.nextLine();
        
        System.out.println("Disponible(true) o alquilada(false)?");
        boolean disponible = sca.nextBoolean();

        Bicicleta bicicleta = new Bicicleta(idbicicleta, tipo, disponible);

        bicicletas.add(bicicleta);

        System.out.println("Bicicleta regristrada");
        System.out.println("");

    }

    //Metodo para registrar un cliente con sus paramentros y agregado a una lista clientes;
    private static void registrarCliente() {
        Scanner sca = new Scanner(System.in);

        System.out.println("Dame el Nombre del cliente");
        String nombreCliente = sca.nextLine();

        System.out.println("Dime el DNI del cliente");
        String dniCliente = sca.nextLine();

        Cliente cliente = new Cliente(nombreCliente, dniCliente);

        clientes.add(cliente);
        System.out.println("Cliente regristrado");

        System.out.println("");
    }

    private static void realizarAlquiler() {
        Scanner sca = new Scanner(System.in);
        System.out.println("Dime el Dni del cliente que solicita alquiler");
        String dnialquiler = sca.nextLine();
        for (Cliente alquilar : clientes){
            if(alquilar.getDni().equalsIgnoreCase(dnialquiler)){
                System.out.println("Indicame el identificador de la bicicleta");
                String idalquiler = sca.nextLine();
                
                for(Bicicleta bici : bicicletas){
                    if(bici.getId().equalsIgnoreCase(idalquiler)){
                        System.out.println("Cuantas horas desea alquilar?");
                        int horas = sca.nextInt();
                         Alquiler alquilada = new Alquiler(bici, horas, 10.00);
                         alquilar.getAlquileres().add(alquilada);
                         bici.setDisponible(false);
                    }else{
                        System.out.println("El identificador no coincide con ninguna bicicleta");
                    }
                }
            }else{
                System.out.println("El DNI no coincide con ningun Cliente");
            }
        }
            
        
    }

    //Metodos para poder mostrar los datos del cliente al recibir su DNI;
    private static void mostrarCliente(String dniconsulta) {
        for (Cliente consulta : clientes) {
            if (consulta.getDni().equalsIgnoreCase(dniconsulta)) {
                System.out.println(consulta);
            }else{
                System.out.println("El DNI no coincide con ningun cliente");
            }

        }

    }

    private static void mostrarCliente() {
        Scanner sca = new Scanner(System.in);
        System.out.println("Dime el DNI del cliente");
        String dniconsulta = sca.nextLine();
        mostrarCliente(dniconsulta);

    }

    
    //Metodo para finalizar un 
    private static void finalizarAlquiler(String idBici) {
        for (Bicicleta consulta : bicicletas) {
            if (consulta.getId().equalsIgnoreCase(idBici)) {
                consulta.setDisponible(true);
                System.out.println("La bicicleta esta disponible");
            }else{
                System.out.println("El Id no pertenece a ninguna bicicleta");
            }

        }
    }

    private static void finalizarAlquiler() {
        Scanner sca = new Scanner(System.in);
        System.out.println("Dime el identificador de la bicicleta");
        String idBici = sca.nextLine();
        finalizarAlquiler(idBici);
    }
}
