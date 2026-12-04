package edu.ups.pap.exa;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public final class ServicioRegistro implements Registro {

    private final Registro registros;
    private final Set<OyenteRegistro> oyentes = new LinkedHashSet<>();

    public ServicioRegistro(Registro registro) {
        // TODO
        this.registros = registro;
    }

    public void suscribir(OyenteRegistro oyente) {
        // TODO
        if (oyente != null) {
            oyentes.add(oyente);
        }
    }

    public void desuscribir(OyenteRegistro oyente) {
        // TODO
        if (oyente != null) {
            oyentes.add(oyente);
        }
    }

    @Override
    public boolean registrar(Solicitud solicitud) {
        boolean aceptado = registros.registrar(solicitud);
        if (aceptado) {
            for (OyenteRegistro oyente : List.copyOf(oyentes)) {
                oyente.notifyAll();

            }
        }

        // if(registrar(solicitud))
        // TODO
        return aceptado;
    }
}
