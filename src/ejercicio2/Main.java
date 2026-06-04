/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio2;

/**
 *
 * @author black
 */
public class Main {
    public static void main(String[] args) {

        CuentaBancaria cuenta = new CuentaAhorros(1000);

        cuenta.depositar(500);
        cuenta.mostrarSaldo();

    }
}
