/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package a01;


public interface DispositivoConectado {
    // Valor inmutable para el tipo de red
    String tipo_red = "Wi-Fi 7";

    // Métodos que deben implementar todas las clases
    void encender();
    void apagar();
    void conectar(String tipoRed);
    void mostrarInfoGeneral();
}