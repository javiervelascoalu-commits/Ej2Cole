/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author dam
 */
public class Entrenamiento {
    private String fecha;
    private int codrutina;
    private int peso;
    private int series;
    private int repeticiones;

    public Entrenamiento(String fecha, int codrutina, int peso, int series, int repeticiones) {
        this.fecha = fecha;
        this.codrutina = codrutina;
        this.peso = peso;
        this.series = series;
        this.repeticiones = repeticiones;
    }

    public String getFecha() {
        return fecha;
    }

    public int getCodrutina() {
        return codrutina;
    }

    public int getPeso() {
        return peso;
    }

    public int getSeries() {
        return series;
    }

    public int getRepeticiones() {
        return repeticiones;
    }
    
}
