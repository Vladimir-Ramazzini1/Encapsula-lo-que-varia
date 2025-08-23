package logica;

public class NotificacionesEmail implements Notificaciones {
    private String email;

    public NotificacionesEmail(String email){
        this.email = email;
    }
    @Override
    public void enviar(String mensaje){
        System.out.println("Enviar Correo al Email: " + email);
        System.out.println(mensaje);
        System.out.println("********************");
    }
    
}
