/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package a01;

public class Television implements DispositivoConectado {

    @Override
    public void encender() {
        System.out.println("La televisión se ha encendido");
    }

    @Override
    public void apagar() {
        System.out.println("La televisión se ha apagado");
    }

    @Override
    public void conectar(String tipoRed) {
        System.out.println("Televisión conectada a " + tipoRed + " y buscando actualizaciones de firmware");
    }

    @Override
    public void mostrarInfoGeneral() {
        System.out.println("Dispositivo conectado a la red");
    }

}



