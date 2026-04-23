/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.edu.itses.estructurashilo.mezcla_io_nio;

import Controller_NIO_IO.Manejador_NIO_IO;

/**
 *
 * @author ferlo
 */
public class Mezcla_IO_NIO {

    public static void main(String[] args) {
        
        Manejador_NIO_IO MNIO = new Manejador_NIO_IO();
        
        MNIO.Importar(); 
        MNIO.Exportar();
    }
}
