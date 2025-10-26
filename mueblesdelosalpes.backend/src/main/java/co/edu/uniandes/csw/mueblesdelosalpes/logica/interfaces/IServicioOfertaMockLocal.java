package co.edu.uniandes.csw.mueblesdelosalpes.logica.interfaces;

import co.edu.uniandes.csw.mueblesdelosalpes.dto.Oferta;
import java.util.List;
import jakarta.ejb.Local;

/**
 * Contrato funcional de los servicios para manejar las ofertas sobre muebles.
 */
@Local
public interface IServicioOfertaMockLocal {

    /**
     * Agrega una nueva oferta al sistema.
     * @param oferta Nueva oferta a registrar.
     */
    public void agregarOferta(Oferta oferta);

    /**
     * Devuelve todas las ofertas registradas.
     * @return Lista de ofertas existentes.
     */
    public List<Oferta> darOfertas();
}
