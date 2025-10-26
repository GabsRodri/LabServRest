package co.edu.uniandes.csw.mueblesdelosalpes.logica.ejb;

import co.edu.uniandes.csw.mueblesdelosalpes.dto.Oferta;
import co.edu.uniandes.csw.mueblesdelosalpes.logica.interfaces.IServicioOfertaMockLocal;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.Stateless;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación mock de los servicios para manejar las ofertas.
 */
@Stateless
public class ServicioOfertaMock implements IServicioOfertaMockLocal {

    private List<Oferta> ofertas;

    @PostConstruct
    private void init() {
        ofertas = new ArrayList<>();
        // Puedes precargar una oferta de ejemplo si quieres:
        Oferta ejemplo = new Oferta();
        ejemplo.setId(1L);
        ejemplo.setNombreMueble("Mesa de Roble");
        ejemplo.setPrecio(350000);
        ejemplo.setComprador("clienteDemo");
        ofertas.add(ejemplo);
    }

    @Override
    public void agregarOferta(Oferta oferta) {
        if (oferta != null) {
            ofertas.add(oferta);
        }
    }

    @Override
    public List<Oferta> darOfertas() {
        return ofertas;
    }
}
