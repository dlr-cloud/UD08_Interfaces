/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package a01;

public class Main {

    public static void main(String[] args) {
        Bombilla bombilla = new Bombilla();
        Television television = new Television();

        bombilla.encender();
        bombilla.apagar();
        bombilla.mostrarInfoGeneral();

        television.encender();
        television.apagar();
        television.mostrarInfoGeneral();

        bombilla.conectar(DispositivoConectado.tipo_red);
        television.conectar(DispositivoConectado.tipo_red);
    }

}
