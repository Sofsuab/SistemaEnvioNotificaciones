package co.edu.uniquindio.poo;

public class NotificacionPush implements Notificacion {
    private final String idDispositivo;

    public NotificacionPush(String idDispositivo) {
        this.idDispositivo = idDispositivo;
    }

    @Override
    public EstadoNoticia enviar(String mensaje) {

        System.out.println("  [PUSH]  → dispositivo " + idDispositivo + ": " + mensaje);
        return EstadoNoticia.ENVIADA;
    }

}
