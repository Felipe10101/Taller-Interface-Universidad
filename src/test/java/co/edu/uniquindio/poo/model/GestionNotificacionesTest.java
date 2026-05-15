package co.edu.uniquindio.poo.model;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class GestionNotificacionesTest {

    @Test
    public void consultarPendientesPorPalabraClaveDebeRetornarSoloNoticiasPendientesConLaPalabra() {
        GestionNotificaciones gestion = new GestionNotificaciones();

        Noticia noticiaPendienteUno = new Noticia(
                "Evento cultural universitario",
                "Presentaciones artisticas para estudiantes",
                "Eventos"
        );
        Noticia noticiaPendienteDos = new Noticia(
                "Nuevo evento deportivo",
                "Torneo interno de la universidad",
                "Deportes"
        );
        Noticia noticiaEnviada = new Noticia(
                "Evento de investigacion",
                "Conferencia de semilleros",
                "Investigacion"
        );
        Noticia noticiaSinPalabra = new Noticia(
                "Convocatoria de becas",
                "Inscripciones abiertas",
                "Academico"
        );

        noticiaEnviada.setEstado(EstadoNoticia.ENVIADA);

        gestion.agregarNoticia(noticiaPendienteUno);
        gestion.agregarNoticia(noticiaPendienteDos);
        gestion.agregarNoticia(noticiaEnviada);
        gestion.agregarNoticia(noticiaSinPalabra);

        List<Noticia> resultado = gestion.consultarPendientesPorPalabraClave("evento");

        assertEquals(2, resultado.size());
        assertTrue(resultado.contains(noticiaPendienteUno));
        assertTrue(resultado.contains(noticiaPendienteDos));
    }

    @Test
    public void consultarPendientesPorPalabraClaveDebeRetornarListaVaciaSiNoHayCoincidencias() {
        GestionNotificaciones gestion = new GestionNotificaciones();

        gestion.agregarNoticia(new Noticia(
                "Convocatoria de becas",
                "Inscripciones abiertas",
                "Academico"
        ));

        List<Noticia> resultado = gestion.consultarPendientesPorPalabraClave("evento");

        assertTrue(resultado.isEmpty());
    }

    @Test
    public void obtenerEtiquetaMasUsadaDebeRetornarLaEtiquetaConMayorCantidadDeNoticias() {
        GestionNotificaciones gestion = new GestionNotificaciones();

        gestion.agregarNoticia(new Noticia(
                "Evento cultural universitario",
                "Presentaciones artisticas",
                "Eventos"
        ));
        gestion.agregarNoticia(new Noticia(
                "Feria de emprendimiento",
                "Muestra de proyectos",
                "Eventos"
        ));
        gestion.agregarNoticia(new Noticia(
                "Convocatoria de becas",
                "Inscripciones abiertas",
                "Academico"
        ));

        String resultado = gestion.obtenerEtiquetaMasUsada();

        assertEquals("Eventos", resultado);
    }

    @Test
    public void obtenerEtiquetaMasUsadaDebeRetornarTextoVacioSiNoHayNoticias() {
        GestionNotificaciones gestion = new GestionNotificaciones();

        String resultado = gestion.obtenerEtiquetaMasUsada();

        assertEquals("", resultado);
    }
}
