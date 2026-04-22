/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.edu.itses.provadv2026.unidad1.mezcla_io_nio;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.*;
import java.util.*;

/**
 *
 * @author zunig
 */
public class Mezcla_IO_NIO {

    public static void main(String[] args) throws IOException {
        Sistema.inicializarSistema();
        
        List <Perro> listaMascotas = new ArrayList<>();
        listaMascotas.add(new Perro(1,"Laika", 8));
        listaMascotas.add(new Perro(2,"Firulais", 4));
        listaMascotas.add(new Perro(3,"Pepe", 2));
        listaMascotas.add(new Perro(4,"Max", 11));
        listaMascotas.add(new Perro(5,"William", 3));
        listaMascotas.add(new Perro(6,"Zeus", 9));
        System.out.println("Registros: " + listaMascotas.size());
        
        exportarMascotasNIO(listaMascotas);
        importarMascotasIO();
    }
    public static void exportarMascotasNIO(List<Perro> lista){
        List<String> lineas = new ArrayList<>();
        lineas.add("ID, Nombre, Edad");
        
        for (Perro p: lista){
            lineas.add(p.toCSV());
        }
        try{
            Path ruta = Paths.get("db_sistema/reporte_perros.csv");
            Files.write(ruta, lineas, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            System.out.println("Archivo CSV creado con NIO");
        }catch(IOException e){
            System.out.println("Error" + e.getMessage()); 
        }
    }
    public static void importarMascotasIO() throws FileNotFoundException, IOException{
        System.out.println("Leyendo archivo");
        File archivo = new File("db_sistema/reporte_perros.csv");
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
        String linea;
        boolean esCabecera = true;

        while ((linea = br.readLine()) != null) {
            if (esCabecera) {
                esCabecera = false;
                continue;
            }
            String[] datos = linea.split(",");
            if (datos.length == 3) {
                Perro p = new Perro(
                    Integer.parseInt(datos[0].trim()), 
                    datos[1].trim(), 
                    Integer.parseInt(datos[2].trim())
                );
                System.out.println(p);
            }
            }
    }catch(IOException e){
        System.out.println("Error el archivo no existe o no se pudo leer");
    }
    }
    
}
