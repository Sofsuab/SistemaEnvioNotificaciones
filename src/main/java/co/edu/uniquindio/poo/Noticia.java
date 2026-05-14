package co.edu.uniquindio.poo;

public class Noticia {
    private String titulo;
    private String descripcion;
    private EstadoNoticia estado;

    public Noticia(String titulo, String descripcion) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.estado = EstadoNoticia.NO_ENVIADA;
    }

    public String getTitulo()           { return titulo; }
    public String getDescripcion()      { return descripcion; }
    public EstadoNoticia getEstado()    { return estado; }

    public void actualizarEstado(EstadoNoticia nuevoEstado) {
        this.estado = nuevoEstado;
    }

    @Override
    public String toString() {
        return "[Noticia] '" + titulo + "' | Estado: " + estado +
                "\n  Descripción: " + descripcion;
    }

}
