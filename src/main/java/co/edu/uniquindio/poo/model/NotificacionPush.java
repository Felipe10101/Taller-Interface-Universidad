package co.edu.uniquindio.poo.model;

public class NotificacionPush implements INotificar {

    private String idDispositivo;

    public NotificacionPush(String idDispositivo) {
        this.idDispositivo = idDispositivo;
    }

    @Override
    public EstadoNoticia enviar(Noticia noticia) {
        if (idDispositivo == null || idDispositivo.isBlank()) {
            return EstadoNoticia.NO_ENVIADA;
        }

        System.out.println("Enviando notificacion push al dispositivo: " + idDispositivo);
        System.out.println("Titulo: " + noticia.getTitulo());
        System.out.println("Descripcion: " + noticia.getDescripcion());

        return EstadoNoticia.ENVIADA;
    }

    public String getIdDispositivo() {
        return idDispositivo;
    }

    public void setIdDispositivo(String idDispositivo) {
        this.idDispositivo = idDispositivo;
    }
}