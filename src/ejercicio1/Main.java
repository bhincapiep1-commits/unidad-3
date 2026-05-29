/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio1;

/**
 *
 * @author black
 */
public class Main {
     public static void main(String[] args) {

        Libro libro = new Libro("POO en Java", "Carlos Pérez", 50000);

        ReporteLibro reporte = new ReporteLibro();
        reporte.generarReporte(libro);

        LibroDAO dao = new LibroDAO();
        dao.guardarLibro(libro);
    }
}
