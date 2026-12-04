package edu.ups.pap.exa;

import java.util.Set;

public final class ConfiguracionRegistro {
    private ConfiguracionRegistro() {
    }

    private final Set<String> DOMINIO = Set.of("ups.edu.ec", "est.ups.edu.ec");

    public static ConfiguracionRegistro obtenerInstancia() {
        // TODO
        return obtenerInstancia();
        // Revisar
    }

    public Set<String> dominiosPermitidos() {
        // TODO
        return DOMINIO;
    }
}
