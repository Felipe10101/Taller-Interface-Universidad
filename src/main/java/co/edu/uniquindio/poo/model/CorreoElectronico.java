package co.edu.uniquindio.poo.model;

public class CorreoElectronico implements INotificar {

    private String email;

    public CorreoElectronico(String email) {
        this.email = email;
    }

    @Override
    public EstadoNoticia enviar(Noticia noticia) {
        if (email == null || email.isBlank()) {
            return EstadoNoticia.NO_ENVIADA;
        }

        System.out.println("Enviando correo a: " + email);
        System.out.println("Titulo: " + noticia.getTitulo());
        System.out.println("Descripcion: " + noticia.getDescripcion());

        return EstadoNoticia.ENVIADA;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}