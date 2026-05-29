/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio3;

/**
 *
 * @author black
 */
public class ValidacionService {
    public boolean validarUsuario(Usuario usuario) {
        return usuario.getNombre() != null &&
               usuario.getContraseña() != null;
    }
}
