package pa2_u2_p7_ec.Pedidos.Domain.Repository;

import java.util.List;
import java.util.Optional;

import pa2_u2_p7_ec.Pedidos.Domain.Model.Factura;

public interface FacturaRepository {

    public void crear(Factura factura);

    public Factura read(Integer id);

    public void update(Factura factura);

    public void delete(Integer id);

    public Optional<Factura> readByNumero(String numero);

    public List<Factura> readAll();

    // Native Query
    public Optional<Factura> readByNumeroNative(String numero);

    public List<Factura> readAllNative();

    // Named Queries
    public Optional<Factura> readByNumeroNamed(String numero);

    public Optional<Factura> readByTotalNamed(Double total);

    // Named Native Queries
    public Optional<Factura> readByNumeroNamedNative(String numero);

    public Optional<Factura> readByTotalNamedNative(double total);
}
