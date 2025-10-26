package co.edu.uniandes.csw.mueblesdelosalpes.servicios;

import co.edu.uniandes.csw.mueblesdelosalpes.dto.Vendedor;
import co.edu.uniandes.csw.mueblesdelosalpes.excepciones.OperacionInvalidaException;
import co.edu.uniandes.csw.mueblesdelosalpes.logica.interfaces.IServicioVendedoresMockLocal;
import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@Stateless
@Path("/Vendedores")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class VendedoresService {

    @EJB
    private IServicioVendedoresMockLocal vendedoresEjb;

    // GET: listar todos los vendedores
    @GET
    @Path("todos/")
    public List<Vendedor> getVendedores() {
        return vendedoresEjb.getVendedores();
    }

    // POST: agregar nuevo vendedor
    @POST
    @Path("agregar/")
    public void agregarVendedor(Vendedor vendedor) throws OperacionInvalidaException {
        vendedoresEjb.agregarVendedor(vendedor);
    }

    // PUT: simular actualización de vendedor (usa agregar)
    @PUT
    @Path("actualizar/")
    public void actualizarVendedor(Vendedor vendedor) throws OperacionInvalidaException {
        vendedoresEjb.agregarVendedor(vendedor);
    }

    // DELETE: eliminar vendedor por ID
    @DELETE
    @Path("eliminar/{id}")
    public void eliminarVendedor(@PathParam("id") long id) throws OperacionInvalidaException {
        vendedoresEjb.eliminarVendedor(id);
    }
}
