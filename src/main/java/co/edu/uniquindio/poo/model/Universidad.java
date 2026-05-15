package co.edu.uniquindio.poo.model;

public class Universidad {

    private String nombre;
    private GestionNotificaciones gestionNotificaciones;

    public Universidad(String nombre) {
        this.nombre = nombre;
        this.gestionNotificaciones = new GestionNotificaciones();
    }

    public void agregarNoticia(Noticia noticia) {
        gestionNotificaciones.agregarNoticia(noticia);
    }

    public void agregarMetodoNotificacion(INotificar metodo) {
        gestionNotificaciones.agregarMetodoNotificacion(metodo);
    }

    public void enviarNoticiasPendientes() {
        gestionNotificaciones.enviarNoticiasPendientes();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public GestionNotificaciones getGestionNotificaciones() {
        return gestionNotificaciones;
    }
}