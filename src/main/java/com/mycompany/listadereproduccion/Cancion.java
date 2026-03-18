/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.listadereproduccion;

/**
 *
 * @author javie
 */
public class Cancion {
    String nombre;
    String artista;
    int duracion;

    // El constructor corregido: titulo entra y se guarda en nombre
    public Cancion(String titulo, String artista, int duracion) {
        this.nombre = titulo; 
        this.artista = artista;
        this.duracion = duracion;
    }
}

