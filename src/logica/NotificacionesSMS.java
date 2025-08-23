package logica;

public class NotificacionesSMS implements Notificaciones{
    private String SMS;

    public NotificacionesSMS(String SMS){
        this.SMS = SMS;
    }
    @Override
    public void enviar(String mensaje){
        System.out.println("Enviar Correo al Email: " + SMS);
        System.out.println(mensaje);
        System.out.println("********************");
    }
}
