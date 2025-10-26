package co.edu.uniandes.csw.mueblesdelosalpes.servicios;

import co.edu.uniandes.csw.mueblesdelosalpes.dto.Oferta;
import co.edu.uniandes.csw.mueblesdelosalpes.logica.interfaces.IServicioOfertaMockLocal;
import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

/**
 * Servicio REST para manejar las ofertas sobre los muebles.
 */
@Stateless
@Path("/oferta")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class OfertaService {

    @EJB
    private IServicioOfertaMockLocal ofertaEjb;

    // GET: obtener todas las ofertas
    @GET
    @Path("ofertas/")
    public List<Oferta> getOfertas() {
        return ofertaEjb.darOfertas();
    }

    // POST: agregar una nueva oferta
    @POST
    @Path("agregar/")
    public void agregarOferta(Oferta oferta) {
        ofertaEjb.agregarOferta(oferta);
    }
}
