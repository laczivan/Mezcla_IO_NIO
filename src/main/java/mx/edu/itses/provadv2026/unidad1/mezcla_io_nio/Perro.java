/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.provadv2026.unidad1.mezcla_io_nio;

/**
 *
 * @author zunig
 */
public class Perro {
    private int id;
    private String nombre;
    private int edad;

    public Perro(int id, String nombre, int edad) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
    }
    
    public String toCSV(){
        return id + ", " + nombre + ", "+ edad;
    }
    
    @Override
    public String toString(){
        return String.format("| ID: %-4d | Nombre: %-10s | Edad: %2d años |", id, nombre, edad);
    }
        
}
