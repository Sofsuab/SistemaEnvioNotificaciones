package co.edu.uniquindio.poo;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

       SistemaEnvioNotificaciones gestor  = new SistemaEnvioNotificaciones();

        // Registrar canales
        gestor.agregarCanal(new NotificacionEmail("estudiante@uqvirtual.edu.co"));
        gestor.agregarCanal(new NotificacionSms("+573001234567"));
        gestor.agregarCanal(new NotificacionPush("device-abc-123"));

        // Registrar noticias
        Noticia n1 = new Noticia(
                "Semana cultural 2025",
                "Del 20 al 24 de mayo en el campus principal."
        );
        Noticia n2 = new Noticia(
                "Cierre de matrículas",
                "El plazo vence el 30 de mayo. No olvides renovar."
        );
        Noticia n3 = new Noticia(
                "Convocatoria becas Icetex",
                "Inscripciones abiertas hasta el 15 de junio."
        );

        gestor.agregarNoticia(n1);
        gestor.agregarNoticia(n2);
        gestor.agregarNoticia(n3);

        // Enviar todas las noticias pendientes
        gestor.enviarTodasPendientes();

        // Ver resumen
        gestor.mostrarResumen();

        // Extensibilidad: nuevo canal sin modificar código existente
        System.out.println("\n[NUEVO CANAL] Agregando WhatsApp...");
        gestor.agregarCanal(new Notificacion() {
            @Override
            public EstadoNoticia enviar(String mensaje) {
                System.out.println("  [WHATSAPP] → wa.me/573009876543: " + mensaje);
                return EstadoNoticia.ENVIADA;
            }
        });

        Noticia n4 = new Noticia(
                "Simulacro de evacuación",
                "Jueves 22 de mayo a las 10:00 a.m. en todos los bloques."
        );
        gestor.agregarNoticia(n4);
        gestor.enviarNoticia(n4);
    }
}
