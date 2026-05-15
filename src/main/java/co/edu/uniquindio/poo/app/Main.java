package co.edu.uniquindio.poo.app;

import co.edu.uniquindio.poo.model.CorreoElectronico;
import co.edu.uniquindio.poo.model.GestionNotificaciones;
import co.edu.uniquindio.poo.model.Noticia;
import co.edu.uniquindio.poo.model.NotificacionPush;
import co.edu.uniquindio.poo.model.Sms;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        GestionNotificaciones gestion = new GestionNotificaciones();

        Noticia noticia1 = new Noticia("Feria universitaria de emprendimiento", "Evento para estudiantes emprendedores", "Eventos");
        Noticia noticia2 = new Noticia("Convocatoria de becas", "Inscripciones abiertas para becas", "Academico");
        Noticia noticia3 = new Noticia("Evento cultural en la universidad", "Presentaciones artisticas", "Eventos");

        gestion.agregarNoticia(noticia1);
        gestion.agregarNoticia(noticia2);
        gestion.agregarNoticia(noticia3);

        gestion.agregarMetodoNotificacion(new CorreoElectronico("estudiante@uqvirtual.edu.co"));
        gestion.agregarMetodoNotificacion(new Sms("3001234567"));
        gestion.agregarMetodoNotificacion(new NotificacionPush("DISP-001"));

        List<Noticia> pendientesEvento = gestion.consultarPendientesPorPalabraClave("evento");

        System.out.println("Noticias pendientes con la palabra evento:");
        for (Noticia noticia : pendientesEvento) {
            System.out.println(noticia);
        }

        System.out.println("Etiqueta mas usada: " + gestion.obtenerEtiquetaMasUsada());

        gestion.enviarNoticiasPendientes();

        System.out.println("Noticias despues de enviar:");
        for (Noticia noticia : gestion.getNoticias()) {
            System.out.println(noticia);
        }
    }
}