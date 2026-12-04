package edu.ups.pap.exa;

import java.util.ArrayList;
import java.util.List;

public final class RegistroAuditoria implements Registro {
    private final Registro siguiente;
    private final List<Intento> intentos = new ArrayList<>();

    public RegistroAuditoria(Registro siguiente) {
        this.siguiente = siguiente;

    }

    @Override
    public boolean registrar(Solicitud solicitud) {
        // TODO

        boolean aceptado = siguiente.registrar(solicitud);
        String codigo = (solicitud == null) ? null : solicitud.codigo();
        intentos.add(new Intento(codigo, aceptado));
        return aceptado;
    }

    public List<Intento> historial() {
        // TODO: return List.copyOf(intentos);
        return List.copyOf(intentos);
    }
}
