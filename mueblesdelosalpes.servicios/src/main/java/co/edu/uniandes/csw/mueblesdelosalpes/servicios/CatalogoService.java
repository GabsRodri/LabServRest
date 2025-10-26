package co.edu.uniandes.csw.mueblesdelosalpes.servicios;

import co.edu.uniandes.csw.mueblesdelosalpes.dto.Mueble;
import co.edu.uniandes.csw.mueblesdelosalpes.logica.interfaces.IServicioCatalogoMockLocal;
import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@Stateless
@Path("/Catalogo")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class CatalogoService {

    @EJB
    private IServicioCatalogoMockLocal catalogoEjb;

    // GET: todos los muebles
    @GET
    @Path("muebles/")
    public List<Mueble> getMuebles() {
        return catalogoEjb.darMuebles();
    }

    // POST: agregar un nuevo mueble
    @POST
    @Path("agregar/")
    public void agregarMueble(Mueble mueble) {
        catalogoEjb.agregarMueble(mueble);
    }

    // PUT: remover un ejemplar (simula actualizar inventario)
    @PUT
    @Path("removerEjemplar/{id}")
    public void removerEjemplar(@PathParam("id") long id) {
        catalogoEjb.removerEjemplarMueble(id);
    }

    // DELETE: eliminar un mueble completamente
    @DELETE
    @Path("eliminar/{id}")
    public void eliminarMueble(@PathParam("id") long id) {
        catalogoEjb.eliminarMueble(id);
    }
}
