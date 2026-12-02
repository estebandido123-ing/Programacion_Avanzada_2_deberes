package pa2_u2_p7_ec.Pedidos.Application;


import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pa2_u2_p7_ec.Pedidos.Domain.Model.Producto;
import pa2_u2_p7_ec.Pedidos.Domain.Repository.ProductoRepository;

@ApplicationScoped
@Transactional
public class ProductoService {

    @Inject
    private ProductoRepository pr;

    public void guardar(Producto producto) {
        this.pr.crear(producto);
    }

    public Producto buscarPorId(Integer id) {
        return this.pr.read(id);
    }

    public void actualizar(Producto producto) {
        this.pr.update(producto);
    }

    public void eliminar(Integer id) {
        this.pr.delete(id);
    }

    public Optional<Producto> buscarPorNombre(String nombre) {
        return this.pr.readByNombre(nombre);
    }

    public List<Producto> buscarTodos() {
        return this.pr.readAll();
    }

    // Native Query
    public Optional<Producto> buscarPorNombreNative(String nombre) {
        return this.pr.readByNombreNative(nombre);
    }

    public List<Producto> buscarTodosNative() {
        return this.pr.readAllNative();
    }

    // Named Queries
    public Optional<Producto> buscarPorNombreNamed(String nombre) {
        return this.pr.readByNombreNamed(nombre);
    }

    public Optional<Producto> buscarPorStockNamed(Integer stock) {
        return this.pr.readByStockNamed(stock);
    }

    // Named Native Queries
    public Optional<Producto> buscarPorNombreNamedNative(String nombre) {
        return this.pr.readByNombreNamedNative(nombre);
    }

    public Optional<Producto> buscarPorPrecioNamedNative(double precio) {
        return this.pr.readByPrecioNamedNative(precio);
    }
}