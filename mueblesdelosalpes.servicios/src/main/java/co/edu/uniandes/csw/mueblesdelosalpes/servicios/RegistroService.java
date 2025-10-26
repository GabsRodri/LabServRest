package co.edu.uniandes.csw.mueblesdelosalpes.servicios;

import co.edu.uniandes.csw.mueblesdelosalpes.dto.Usuario;
import co.edu.uniandes.csw.mueblesdelosalpes.excepciones.OperacionInvalidaException;
import co.edu.uniandes.csw.mueblesdelosalpes.logica.interfaces.IServicioRegistroMockLocal;
import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@Stateless
@Path("/Registro")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class RegistroService {

    @EJB
    private IServicioRegistroMockLocal registroEjb;

    // GET: listar todos los clientes
    @GET
    @Path("clientes/")
    public List<Usuario> getClientes() {
        return registroEjb.darClientes();
    }

    // POST: registrar un nuevo usuario
    @POST
    @Path("registrar/")
    public void registrarUsuario(Usuario usuario) throws OperacionInvalidaException {
        registroEjb.registrar(usuario);
    }

    // PUT: simular actualización (reutiliza registrar)
    @PUT
    @Path("actualizar/")
    public void actualizarUsuario(Usuario usuario) throws OperacionInvalidaException {
        registroEjb.registrar(usuario);
    }

    // DELETE: eliminar usuario por login
    @DELETE
    @Path("eliminar/{login}")
    public void eliminarUsuario(@PathParam("login") String login) throws OperacionInvalidaException {
        registroEjb.eliminarCliente(login);
    }
}
