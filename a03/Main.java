/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package a03;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        
        // Lista de tipo Notificable (polimorfismo)
        List<Notificable> canales = new ArrayList<>();
        
        canales.add(new NotificacionEmail());
        canales.add(new NotificacionSMS());
        canales.add(new NotificacionPush());
        
        String mensaje = "Mantenimiento urgente del servidor";
        
        // Enviar a todos los canales
        for (Notificable canal : canales) {
            canal.enviarNotificacion(mensaje);
        }
    }
}