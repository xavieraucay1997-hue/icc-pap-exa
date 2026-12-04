package edu.ups.pap.exa;

public final class RegistroBase implements Registro {
    public RegistroBase() {
    }

    @Override
    public boolean registrar(Solicitud solicitud) {
        // TODO
        return solicitud != null && solicitud.codigo() != null && !solicitud.isBlank();
    }
}
