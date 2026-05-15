package co.edu.uniquindio.poo.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GestionNotificaciones {

    private List<Noticia> noticias;
    private List<INotificar> metodosNotificacion;

    public GestionNotificaciones() {
        this.noticias = new ArrayList<>();
        this.metodosNotificacion = new ArrayList<>();
    }

    public void agregarNoticia(Noticia noticia) {
        if (noticia != null) {
            noticias.add(noticia);
        }
    }

    public void agregarMetodoNotificacion(INotificar metodo) {
        if (metodo != null) {
            metodosNotificacion.add(metodo);
        }
    }

    public void enviarNoticia(Noticia noticia) {
        if (noticia == null || metodosNotificacion.isEmpty()) {
            return;
        }

        boolean enviada = false;

        for (INotificar metodo : metodosNotificacion) {
            EstadoNoticia estadoResultado = metodo.enviar(noticia);

            if (estadoResultado == EstadoNoticia.ENVIADA) {
                enviada = true;
            }
        }

        if (enviada) {
            noticia.setEstado(EstadoNoticia.ENVIADA);
        } else {
            noticia.setEstado(EstadoNoticia.NO_ENVIADA);
        }
    }

    public void enviarNoticiasPendientes() {
        for (Noticia noticia : noticias) {
            if (noticia.getEstado() == EstadoNoticia.PENDIENTE) {
                enviarNoticia(noticia);
            }
        }
    }

    public List<Noticia> consultarPendientesPorPalabraClave(String palabra) {
        List<Noticia> noticiasEncontradas = new ArrayList<>();

        if (palabra == null || palabra.isBlank()) {
            return noticiasEncontradas;
        }

        String palabraBuscada = palabra.toLowerCase();

        for (Noticia noticia : noticias) {
            boolean estaPendiente = noticia.getEstado() == EstadoNoticia.PENDIENTE;
            boolean contienePalabra = noticia.getTitulo().toLowerCase().contains(palabraBuscada);

            if (estaPendiente && contienePalabra) {
                noticiasEncontradas.add(noticia);
            }
        }

        return noticiasEncontradas;
    }

    public String obtenerEtiquetaMasUsada() {
        if (noticias.isEmpty()) {
            return "";
        }

        Map<String, Integer> conteoEtiquetas = new HashMap<>();

        for (Noticia noticia : noticias) {
            String etiqueta = noticia.getEtiqueta();

            if (etiqueta != null && !etiqueta.isBlank()) {
                conteoEtiquetas.put(etiqueta, conteoEtiquetas.getOrDefault(etiqueta, 0) + 1);
            }
        }

        String etiquetaMasUsada = "";
        int mayorCantidad = 0;

        for (Map.Entry<String, Integer> entrada : conteoEtiquetas.entrySet()) {
            if (entrada.getValue() > mayorCantidad) {
                etiquetaMasUsada = entrada.getKey();
                mayorCantidad = entrada.getValue();
            }
        }

        return etiquetaMasUsada;
    }

    public List<Noticia> getNoticias() {
        return noticias;
    }

    public List<INotificar> getMetodosNotificacion() {
        return metodosNotificacion;
    }
}