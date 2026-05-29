/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio3;

/**
 *
 * @author black
 */
public class Main {
 public static void main(String[] args) {

        Animal animal = new Perro();

        animal.correr();
        
        
       //Este código genera error de compilación porque la referencia Animal no conoce el método correr().

        //Aunque el objeto realmente sea Perro, Java solo permite acceder a métodos definidos en la clase base.
    }   
}
