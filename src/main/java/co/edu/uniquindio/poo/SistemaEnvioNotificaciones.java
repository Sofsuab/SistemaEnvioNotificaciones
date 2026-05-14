package co.edu.uniquindio.poo;

import java.util.ArrayList;
import java.util.List;

public class SistemaEnvioNotificaciones {
    private final List<Notificacion>  notificaciones   = new ArrayList<>();
    private final List<Noticia>           noticias = new ArrayList<>();

    public void agregarCanal(Notificacion notificacion) {

        notificaciones.add(notificacion);
    }

    public void removerCanal(Notificacion notificacion) {
        notificaciones.remove(notificacion);
    }

    public void agregarNoticia(Noticia noticia) {
        noticias.add(noticia);
    }

    public void enviarNoticia(Noticia noticia) {
        if (notificaciones.isEmpty()) {
            System.out.println("[AVISO] No hay canales registrados.");
            noticia.actualizarEstado(EstadoNoticia.PENDIENTE);
            return;
        }

        String mensaje = "[UQ] " + noticia.getTitulo() +
                " – " + noticia.getDescripcion();

        System.out.println("\n→ Enviando: \"" + noticia.getTitulo() + "\"");

        EstadoNoticia estadoFinal = EstadoNoticia.ENVIADA;

        for (Notificacion notificacion :notificaciones) {
            EstadoNoticia resultado = notificacion.enviar(mensaje);
            if (resultado != EstadoNoticia.ENVIADA) {
                estadoFinal = EstadoNoticia.PENDIENTE;
            }
        }

        noticia.actualizarEstado(estadoFinal);
        System.out.println("  Estado actualizado: " + noticia.getEstado());
    }

    public void enviarTodasPendientes() {
        for (Noticia n : noticias) {
            if (n.getEstado() != EstadoNoticia.ENVIADA) {
                enviarNoticia(n);
            }
        }
    }

    public void mostrarResumen() {
        System.out.println("\n═══ Resumen de noticias ═══");
        for (Noticia n : noticias) {
            System.out.println(n);
        }
    }
}
