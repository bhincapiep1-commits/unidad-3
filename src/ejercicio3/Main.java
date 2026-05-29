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

        SistemaMensajes sistema = new SistemaMensajes();

        Mensajero email = new MensajeroEmail();
        Mensajero sms = new MensajeroSMS();
        Mensajero push = new MensajeroPush();

        sistema.enviar(email, "Bienvenido al sistema");
        sistema.enviar(sms, "Código de verificación");
        sistema.enviar(push, "Nueva actualización disponible");
    }
}
