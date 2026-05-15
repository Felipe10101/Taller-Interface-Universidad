package co.edu.uniquindio.poo.model;

public class Noticia {

    private String titulo;
    private String descripcion;
    private String etiqueta;
    private EstadoNoticia estado;

    public Noticia(String titulo, String descripcion, String etiqueta) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.etiqueta = etiqueta;
        this.estado = EstadoNoticia.PENDIENTE;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getEtiqueta() {
        return etiqueta;
    }

    public void setEtiqueta(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    public EstadoNoticia getEstado() {
        return estado;
    }

    public void setEstado(EstadoNoticia estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Noticia{" +
                "titulo='" + titulo + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", etiqueta='" + etiqueta + '\'' +
                ", estado=" + estado +
                '}';
    }
}