package co.edu.uniquindio.poo;

public class NotificacionSms implements Notificacion {

    private final String numeroTelefono;

    public NotificacionSms(String numeroTelefono) {
        this.numeroTelefono = numeroTelefono;
    }

    @Override
    public EstadoNoticia enviar(String mensaje) {
        // Aquí iría la lógica real de envío (Twilio, AWS SNS, etc.)
        System.out.println("  [SMS]   → " + numeroTelefono + ": " + mensaje);
        return EstadoNoticia.ENVIADA;
    }

}
