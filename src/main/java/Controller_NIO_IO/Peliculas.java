/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller_NIO_IO;

/**
 *
 * @author ferlo
 */
public class Peliculas {
    
    public String nombre;
    public String genero;
    public String productora;

    public Peliculas(String nombre, String genero, String productora) {
        this.nombre = nombre;
        this.genero = genero;
        this.productora = productora;
    }

    public String getProductora() {
        return productora;
    }

    public void setProductora(String productora) {
        this.productora = productora;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    
    
    
}
