package logica;

public class Notificador {
    private Notificaciones estrategia;
    
    public void setEstrategia(Notificaciones estrategia) {
        this.estrategia = estrategia;
    }
    
    public void enviar(String mensaje) {
        if (estrategia == null) {
            System.out.println("Error: No se configuró método de notificación");
            return;
        }
        estrategia.enviar(mensaje);
    }
}
