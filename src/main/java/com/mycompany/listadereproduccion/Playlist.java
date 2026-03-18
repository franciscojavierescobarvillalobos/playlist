/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.listadereproduccion;

/**
 *
 * @author javie
 */
public class Playlist {
    String nombre;
    Cancion[] canciones = new Cancion[20];
    int totalCanciones = 0;

    public Playlist(String nombre) {
        this.nombre = nombre;
    }

    // Método para meter canciones al arreglo
    public void agregarCancion(String nombre, String artista, int duracion) {
        if (totalCanciones < canciones.length) {
            canciones[totalCanciones] = new Cancion(nombre, artista, duracion);
            totalCanciones++;
        } else {
            System.out.println("Carnal, la playlist ya está llena (máx 20).");
        }
    }

    // Método para imprimir la lista en consola
    public void mostrarPlaylist() {
        System.out.println("--- Playlist: " + this.nombre + " ---");
        for (int i = 0; i < totalCanciones; i++) {
            System.out.println((i+1) + ". " + canciones[i].nombre + " - " + canciones[i].artista);
        }
    }

    // Suma los segundos/minutos de todas las rolas
    public int duracionTotal() {
        int suma = 0;
        for (int i = 0; i < totalCanciones; i++) {
            suma += canciones[i].duracion;
        }
        return suma;
    }

    // Busca si una rola está en la lista (devuelve true o false)
    public boolean buscarCancion(String nombreBuscado) {
        for (int i = 0; i < totalCanciones; i++) {
            if (canciones[i].nombre.equalsIgnoreCase(nombreBuscado.trim())) {
                return true;
            }
        }
        return false;
    }

    // Encuentra el objeto Cancion con la duración más alta
    public Cancion cancionMasLarga() {
        if (totalCanciones == 0) return null;
        Cancion masLarga = canciones[0];
        for (int i = 1; i < totalCanciones; i++) {
            if (canciones[i].duracion > masLarga.duracion) {
                masLarga = canciones[i];
            }
        }
        return masLarga;
    }
}

