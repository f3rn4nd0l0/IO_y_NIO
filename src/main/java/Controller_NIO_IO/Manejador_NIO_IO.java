/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller_NIO_IO;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ferlo
 */
public class Manejador_NIO_IO {

    
    File Carpeta = new File("Reporte_Peliculas_Registradas.csv");

    public void Importar(){
        

        
        List<String> peli = new ArrayList<>();
        String Delimitador = ",";

        peli.add(String.join(Delimitador, "Nombre", "Genero", "Productora"));
        peli.add(String.join(Delimitador, "Proyecto fin del mundo", "Accion", "Amazon"));
        peli.add(String.join(Delimitador, "IT", "Terror", "Warner Bros"));
        peli.add(String.join(Delimitador,"Los increibles", "Animada", "Pixar"));
        peli.add(String.join(Delimitador,"Los piratas del Caribe", "Accion", "Disney"));
        peli.add(String.join(Delimitador,"La maldición de la momia", "Terror", "Warner Bros"));
        
        try{
            Files.write(Carpeta.toPath(), peli, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            
        }catch(IOException e){
            e.printStackTrace();
        }
        
    }
    
    public void Exportar(){
        
        
        try{BufferedReader bf = new BufferedReader(new FileReader(Carpeta));
        String line;
        boolean primero = true;
        
         while ((line = bf.readLine()) != null) {
            if (primero) {
                primero = false;
                continue;
            }
            String[] datos = line.split(",");
            if (datos.length == 4) {
                System.out.println(datos[0]);
                System.lineSeparator();
                System.out.println(datos[1]);
                System.lineSeparator();
                System.out.println(datos[2]);
                System.lineSeparator();
                System.out.println(datos[2]);
              
                
            }

            }
            
            
        }catch(Exception e){
            System.err.print("Error en la parte de IO" + e.getMessage());
        }
        
    }
    

        
    
}
