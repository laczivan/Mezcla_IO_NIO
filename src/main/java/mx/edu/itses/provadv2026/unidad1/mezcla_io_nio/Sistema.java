/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.provadv2026.unidad1.mezcla_io_nio;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 *
 * @author zunig
 */
public class Sistema {
    public static final String DIRECTORIO_DB = "db_sistema";
    public static final String ARCHIVO_NOMBRE =  "reporte_perros.csv";
    public static final  String RUTA_COMPLETA = DIRECTORIO_DB + "/" + ARCHIVO_NOMBRE;
    
    public static void main(String[] args) {
        inicializarSistema();
    }
    public static void inicializarSistema(){
        try{
            Path path = Paths.get(DIRECTORIO_DB);
          if(Files.notExists(path)){
              Files.createDirectory(path);
              System.out.println("Carpeta: " + DIRECTORIO_DB + " creado con exito");
          } else{
              System.out.println("El directorio ya existe");
          } 
        }catch(IOException e){
            System.out.println("Error, no se pudo crear el directorio raiz " + e.getMessage());
        }
    }
}
