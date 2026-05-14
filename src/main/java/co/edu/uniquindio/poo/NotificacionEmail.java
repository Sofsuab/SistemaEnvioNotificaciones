package co.edu.uniquindio.poo;

public class NotificacionEmail  implements  Notificacion {
    private final String email;

    public NotificacionEmail(String email) {
        this.email = email;
    }

    @Override
    public EstadoNoticia enviar(String mensaje) {
        // Aquí iría la lógica real de envío (JavaMail, etc.)
        System.out.println("  [EMAIL] → " + email + ": " + mensaje);
        return EstadoNoticia.ENVIADA;
    }
}
