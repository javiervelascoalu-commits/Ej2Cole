/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.List;

/**
 *
 * @author dam
 */
public class Cliente {
    private String dni;
    private String nombre;
    private int suscripcion;
    private List <Entrenamiento> entrenamientos;

    public Cliente(String dni, String nombre, int suscripcion) {
        this.dni = dni;
        this.nombre = nombre;
        this.suscripcion = suscripcion;
    }

    public Cliente(Empresa entrenamientos) {
        this.entrenamientos = entrenamientos;
    }

    public String getDni() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }

    public int getSuscripcion() {
        return suscripcion;
    }

    public Empresa getEntrenamientos() {
        return entrenamientos;
    }
    
    
    
}
