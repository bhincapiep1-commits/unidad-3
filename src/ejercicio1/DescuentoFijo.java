/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio1;

/**
 *
 * @author black
 */
public class DescuentoFijo extends Descuento{
    private double descuento;

    public DescuentoFijo(double descuento) {
        this.descuento = descuento;
    }

    @Override
    public double aplicarDescuento(double precio) {
        return precio - descuento;
    }
}
