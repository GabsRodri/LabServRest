package co.edu.uniandes.csw.mueblesdelosalpes.servicios;

import co.edu.uniandes.csw.mueblesdelosalpes.dto.Usuario;
import co.edu.uniandes.csw.mueblesdelosalpes.excepciones.AutenticacionException;
import co.edu.uniandes.csw.mueblesdelosalpes.logica.interfaces.IServicioSeguridadMockLocal;
import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

@Stateless
@Path("/Seguridad")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class SeguridadService {

    @EJB
    private IServicioSeguridadMockLocal seguridadEjb;

    // GET: prueba de vida
    @GET
    @Path("estado/")
    public String estado() {
        return "Servicio de seguridad disponible.";
    }

    // POST: ingresar usuario al sistema
    @POST
    @Path("ingresar/")
    public Usuario ingresar(Usuario usuario) throws AutenticacionException {
        return seguridadEjb.ingresar(usuario.getLogin(), usuario.getContraseña());
    }

    // PUT: cambio de contraseña simulado
    @PUT
    @Path("cambiarClave/")
    public Usuario cambiarClave(Usuario usuario) throws AutenticacionException {
        // no hay método en el backend, así que reusa ingresar() como validación
        return seguridadEjb.ingresar(usuario.getLogin(), usuario.getContraseña());
    }

    // DELETE: cierre de sesión simulado
    @DELETE
    @Path("cerrarSesion/{login}")
    public void cerrarSesion(@PathParam("login") String login) {
        // No hay lógica real, solo simula cierre
        System.out.println("Sesión finalizada para: " + login);
    }
}
