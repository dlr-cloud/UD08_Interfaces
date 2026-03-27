/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package a02;

public class Main {
    public static void main(String[] args) {
        // Se recomienda usar la interfaz para mayor flexibilidad
        MetodoPago bizum = new PagoBizum();
        MetodoPago tarjeta = new PagoTarjeta();

        bizum.procesarPago(200);
        tarjeta.procesarPago(100);

        bizum.generarFactura(200);
        tarjeta.generarFactura(100);
    }
}