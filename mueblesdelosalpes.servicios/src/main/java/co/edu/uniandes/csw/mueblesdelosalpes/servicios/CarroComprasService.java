package co.edu.uniandes.csw.mueblesdelosalpes.servicios;

import co.edu.uniandes.csw.mueblesdelosalpes.dto.Mueble;
import co.edu.uniandes.csw.mueblesdelosalpes.dto.Usuario;
import co.edu.uniandes.csw.mueblesdelosalpes.logica.interfaces.IServicioCarritoMockLocal;
import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

@Stateless
@Path("/CarroCompras")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class CarroComprasService {

    @EJB
    private IServicioCarritoMockLocal carritoEjb;

    // GET: listar los muebles del carrito
    @GET
    @Path("muebles/")
    public ArrayList<Mueble> getInventario() {
        return carritoEjb.getInventario();
    }

    // GET: obtener totales (precio y unidades)
    @GET
    @Path("totales/")
    public Map<String, Object> getTotales() {
        Map<String, Object> totales = new HashMap<>();
        totales.put("precioTotal", carritoEjb.getPrecioTotalInventario());
        totales.put("totalUnidades", carritoEjb.getTotalUnidades());
        return totales;
    }

    // POST: agregar un nuevo mueble
    @POST
    @Path("agregar/")
    public ArrayList<Mueble> agregarItem(Mueble mueble) {
        carritoEjb.agregarItem(mueble);
        return carritoEjb.getInventario();
    }

    // PUT: recalcular totales (no cambia nada, pero simula actualización)
    @PUT
    @Path("recalcular/")
    public void recalcular() {
        carritoEjb.recalcularInventarioTotal();
    }

    // DELETE: limpiar el carrito completo
    @DELETE
    @Path("limpiar/")
    public void limpiarCarrito() {
        carritoEjb.limpiarLista();
    }

    // POST extra: simular compra
    @POST
    @Path("comprar/")
    public void comprar(Usuario usuario) {
        carritoEjb.comprar(usuario);
    }
}
