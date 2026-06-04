/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio2;

/**
 *
 * @author black
 */
public class BancaVirtual implements Transferencia, PagoFactura{
    
    @Override
    public void transferir(double monto) {
        System.out.println("Transferencia realizada por: $" + monto);
    }

    @Override
    public void pagarFactura(double monto) {
        System.out.println("Factura pagada por: $" + monto);
    }
}
