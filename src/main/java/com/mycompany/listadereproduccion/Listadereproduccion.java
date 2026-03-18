/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.listadereproduccion;

/**
 *
 * @author javie
 */
public class Listadereproduccion {
  public static void main(String[] args) {
        // Creamos la playlist
        Playlist p = new Playlist("Rock");
        
        // Agregamos las rolas
        p.agregarCancion("Numb", "Linkin Park", 200);
        p.agregarCancion("Bohemian Rhapsody", "Queen", 350);
        p.agregarCancion("Enter Sandman", "Metallica", 330);
        
        // Ejecutamos los métodos
        p.mostrarPlaylist();
        
        System.out.println("\n> Duracion total: " + p.duracionTotal() + " segundos.");
        
        System.out.println("> ¿Existe Numb en la lista?: " + p.buscarCancion("Numb"));
        
        Cancion larga = p.cancionMasLarga();
        if (larga != null) {
            System.out.println("> La cancion mas larga es: " + larga.nombre + " (" + larga.duracion + " segs)");
        }
    }
}  
