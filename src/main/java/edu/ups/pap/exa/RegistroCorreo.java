package edu.ups.pap.exa;

import java.util.Objects;
import java.util.Set;
import java.util.regex.Pattern;

public final class RegistroCorreo implements Registro {
    // private final Registro siguiente;
    private static final Pattern PATRON_LOCAL = Pattern.compile("^")
    private final Registro siguiente;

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
        if(solicitud = null || esCorreoValido(solicitud.correo())){
            if(correo ==null || correo.isEmpty()){
                return false;
            }
            int arroba = correo.indexOf("@");
            if(arroba <= 0 || arroba!=correo.lastIndexof("@"))
    
        }
       // return siguiente.registrar(solicitud)
        


        if(!PATRON_LOCAL.matcher(local).matches()){
            return false;
        }

        Set<String> permitidos = ConfiguracionRegistro.obtenerInstancia().dominiosPermitidos();
        return permitidos.contains(dominio);
    }
}
