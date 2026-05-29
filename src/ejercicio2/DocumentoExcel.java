/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio2;

/**
 *
 * @author black
 */
public class DocumentoExcel extends Documento {
     @Override
    public void exportar(String contenido) {
        System.out.println("Exportando Excel: " + contenido);
    }
}
