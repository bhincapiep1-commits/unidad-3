/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio3;

/**
 *
 * @author black
 */
public class PagoPaypal implements MetodoPago{
    @Override
    public void pagar(double monto) {
        System.out.println("Pagando con PayPal: $" + monto);
    }
}
