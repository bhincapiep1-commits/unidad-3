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

        GestorDocumento gestor = new GestorDocumento();

        Documento pdf = new DocumentoPDF();
        Documento word = new DocumentoWord();
        Documento excel = new DocumentoExcel();

        gestor.exportarDocumento(pdf, "Informe de ventas");
        gestor.exportarDocumento(word, "Carta laboral");
        gestor.exportarDocumento(excel, "Datos financieros");
    }
}
