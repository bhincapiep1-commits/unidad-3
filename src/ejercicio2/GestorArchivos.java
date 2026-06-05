/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio2;

/**
 *
 * @author black
 */
public class GestorArchivos {
     private Almacenamiento almacenamiento;

    public GestorArchivos(Almacenamiento almacenamiento) {
        this.almacenamiento = almacenamiento;
    }

    public void guardar(String nombre) {
        almacenamiento.guardarArchivo(nombre);
    }

    public void recuperar(String nombre) {
        almacenamiento.recuperarArchivo(nombre);
    }
}
