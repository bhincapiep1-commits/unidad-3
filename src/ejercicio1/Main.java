/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio1;

/**
 *
 * @author black
 */
public class Main {
    public static void main(String[] args) {

        Tienda tienda = new Tienda();

        Descuento descuento1 = new DescuentoPorcentaje(10);
        tienda.mostrarPrecioFinal(descuento1, 500);

        Descuento descuento2 = new DescuentoFijo(50);
        tienda.mostrarPrecioFinal(descuento2, 500);
    }
}
