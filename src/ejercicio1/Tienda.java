/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio1;

/**
 *
 * @author black
 */
public class Tienda {
    public void mostrarPrecioFinal(Descuento descuento, double precio) {
        double total = descuento.aplicarDescuento(precio);
        System.out.println("Precio final: $" + total);
    }
}
