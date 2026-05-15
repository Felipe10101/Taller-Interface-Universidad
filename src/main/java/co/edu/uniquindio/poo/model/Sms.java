package co.edu.uniquindio.poo.model;

public class Sms implements INotificar {

    private String numeroTelefono;

    public Sms(String numeroTelefono) {
        this.numeroTelefono = numeroTelefono;
    }

    @Override
    public EstadoNoticia enviar(Noticia noticia) {
        if (numeroTelefono == null || numeroTelefono.isBlank()) {
            return EstadoNoticia.NO_ENVIADA;
        }

        return EstadoNoticia.ENVIADA;
    }

    public String getNumeroTelefono() {
        return numeroTelefono;
    }

    public void setNumeroTelefono(String numeroTelefono) {
        this.numeroTelefono = numeroTelefono;
    }
}