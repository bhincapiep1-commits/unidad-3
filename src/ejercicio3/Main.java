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

        Usuario usuario = new Usuario("admin", "1234");

        ValidacionService validacion = new ValidacionService();
        System.out.println(validacion.validarUsuario(usuario));

        AutenticacionService auth = new AutenticacionService();
        System.out.println(auth.autenticar(usuario));
    } 
}
