package main;
import logica.NotificacionesEmail;
import logica.NotificacionesSMS;
import logica.Notificaciones;
import logica.Notificador;

public class Main {
    public static void main(String[] args) {
        // Crear el notificador
        Notificador notificador = new Notificador();
        
        // Crear diferentes métodos de notificación
        Notificaciones email = new NotificacionesEmail("usuario@ejemplo.com");
        Notificaciones sms = new NotificacionesSMS("+1234567890");
        
        // Usar diferentes métodos de notificación
        System.out.println("=== SISTEMA DE NOTIFICACIONES ===\n");
        
        // Notificar por email
        notificador.setEstrategia(email);
        notificador.enviar("¡Bienvenido al sistema!");
        
        // Notificar por SMS
        notificador.setEstrategia(sms);
        notificador.enviar("Su código de verificación es: 1234");
    }
}
