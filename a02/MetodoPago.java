/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package a02;

public interface MetodoPago {
    double IVA = 0.21; // 21% como decimal

    void procesarPago(double importe);
    void logTransaccion();
    void generarFactura(double importe);
}