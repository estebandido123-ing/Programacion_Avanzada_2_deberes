package pa2_u2_p7_ec.Pedidos.Domain.Repository;

import java.util.List;
import java.util.Optional;

import pa2_u2_p7_ec.Pedidos.Domain.Model.Producto;

public interface ProductoRepository {

    public void crear(Producto producto);

    public Producto read(Integer id);

    public void update(Producto producto);

    public void delete(Integer id);

    public Optional<Producto> readByNombre(String nombre);

    public List<Producto> readAll();

    // Native Query
    public Optional<Producto> readByNombreNative(String nombre);

    public List<Producto> readAllNative();

    // Named Queries
    public Optional<Producto> readByNombreNamed(String nombre);

    public Optional<Producto> readByStockNamed(Integer stock);

    // Named Native Queries
    public Optional<Producto> readByNombreNamedNative(String nombre);

    public Optional<Producto> readByPrecioNamedNative(double precio);
}