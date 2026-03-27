/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package a02;

public class PagoBizum implements MetodoPago {

    @Override
    public void procesarPago(double importe) {
        System.out.println("Procesando pago de Bizum de " + importe + "€");
    }

    @Override
    public void logTransaccion() {
        System.out.println("Transacción de Bizum registrada");
    }

    @Override
    public void generarFactura(double importe) {
        logTransaccion(); // registra la transacción
        double total = importe + (importe * IVA); // aplica IVA
        System.out.println("Factura de Bizum generada. Importe final con IVA: " + total + "€");
    }
}