/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio2;

/**
 *
 * @author black
 */
public class CajeroAutomatico implements Retiro {
     @Override
    public void retirar(double monto) {
        System.out.println("Retiro realizado por: $" + monto);
    }
}
