package edu.ups.pap.exa;

import java.util.Objects;
import java.util.Set;
import java.util.regex.Pattern;

public final class RegistroCorreo implements Registro {
    private final Registro siguiente;
    private static final Pattern patronLocal = Pattern.compile("^[A-Za-z0-9](?:[A-Za-z0-9._-]*[A-Za-z0-9]?$");
    // private static final Solicitud correo;

    public RegistroCorreo(Registro siguiente) {
        // TODO
        this.siguiente = Objects.requireNonNull(siguiente);
    }

    /**
     * (non-Javadoc)
     * Validar que la solicitud y el correo de esta no sean nulos
     * Validar que cumpla con la expresion regular
     * Validar que se registre siguiente.registrar(solicitud)
     * 
     * @see edu.ups.pap.exa.Registro#registrar(edu.ups.pap.exa.Solicitud)
     */
    @Override
    public boolean registrar(Solicitud solicitud) {
        // TODO
        /*
         * if(solicitud == null || correoValido(solicitud.correo())){
         * if(correo == null || correo.isEmpty()){
         * return false;
         * }
         * int arroba = siguiente.indexOf("@");
         * if(arroba <= 0 || arroba != correo()){
         * return false;
         * }
         * String local = correo.subString(0, arroba);
         * String dominio = correo.subString(arroba+ 1).toLowerCase();
         * 
         * }
         * 
         * 
         * 
         * 
         * CharSequence local;
         * if(!patronLocal.matcher(local).matches()){
         * return false;
         * }
         * 
         * Set<String> permitidos =
         * ConfiguracionRegistro.obtenerInstancia().dominiosPermitidos();
         * Object dominio;
         * return permitidos.contains(dominio);
         * }
         */
        return false;
    }
}
