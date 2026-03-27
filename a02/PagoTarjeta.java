/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package a02;

public class PagoTarjeta implements MetodoPago {

    @Override
    public void procesarPago(double importe) {
        System.out.println("Procesando pago con tarjeta de " + importe + "€");
    }

    @Override
    public void logTransaccion() {
        System.out.println("Transacción con tarjeta registrada.");
    }

    @Override
    public void generarFactura(double importe) {
        logTransaccion();
        double total = importe + (importe * IVA);
        System.out.println("Factura tarjeta generada. Importe final con IVA: " + total + "€");
    }
}