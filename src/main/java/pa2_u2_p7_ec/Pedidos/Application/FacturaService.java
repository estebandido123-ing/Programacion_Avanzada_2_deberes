package pa2_u2_p7_ec.Pedidos.Application;


import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pa2_u2_p7_ec.Pedidos.Domain.Model.Factura;
import pa2_u2_p7_ec.Pedidos.Domain.Repository.FacturaRepository;

@ApplicationScoped
@Transactional
public class FacturaService {

    @Inject
    private FacturaRepository fr;

    public void guardar(Factura factura) {
        this.fr.crear(factura);
    }

    public Factura buscarPorId(Integer id) {
        return this.fr.read(id);
    }

    public void actualizar(Factura factura) {
        this.fr.update(factura);
    }

    public void eliminar(Integer id) {
        this.fr.delete(id);
    }

    public Optional<Factura> buscarPorNumero(String numero) {
        return this.fr.readByNumero(numero);
    }

    public List<Factura> buscarTodos() {
        return this.fr.readAll();
    }

    // Native Query
    public Optional<Factura> buscarPorNumeroNative(String numero) {
        return this.fr.readByNumeroNative(numero);
    }

    public List<Factura> buscarTodosNative() {
        return this.fr.readAllNative();
    }

    // Named Queries
    public Optional<Factura> buscarPorNumeroNamed(String numero) {
        return this.fr.readByNumeroNamed(numero);
    }

    public Optional<Factura> buscarPorTotalNamed(Double total) {
        return this.fr.readByTotalNamed(total);
    }

    // Named Native Queries
    public Optional<Factura> buscarPorNumeroNamedNative(String numero) {
        return this.fr.readByNumeroNamedNative(numero);
    }

    public Optional<Factura> buscarPorTotalNamedNative(double total) {
        return this.fr.readByTotalNamedNative(total);
    }
}