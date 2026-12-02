package pa2_u2_p7_ec.Pedidos.Infraestructure.Persistence.Repository;


import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import pa2_u2_p7_ec.Pedidos.Domain.Model.Producto;
import pa2_u2_p7_ec.Pedidos.Domain.Repository.ProductoRepository;

@ApplicationScoped
public class ProductoRepositoryImpl implements ProductoRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void crear(Producto producto) {
        this.entityManager.persist(producto);
    }

    @Override
    public Producto read(Integer id) {
        return this.entityManager.find(Producto.class, id);
    }

    @Override
    public void update(Producto producto) {
        this.entityManager.merge(producto);
    }

    @Override
    public void delete(Integer id) {
        Producto producto = this.read(id);
        this.entityManager.remove(producto);
    }

    @Override
    public Optional<Producto> readByNombre(String nombre) {
        try {
            TypedQuery<Producto> query = this.entityManager.createQuery(
                    "SELECT p FROM Producto p WHERE p.nombre = :nombreVariable", Producto.class);
            query.setParameter("nombreVariable", nombre);
            return Optional.of(query.getSingleResult());
        } catch (NoResultException e) {
            return Optional.empty();
        }
    }

    @Override
    public List<Producto> readAll() {
        TypedQuery<Producto> query = this.entityManager.createQuery("SELECT p FROM Producto p", Producto.class);
        return query.getResultList();
    }

    @Override
    public Optional<Producto> readByNombreNative(String nombre) {
        try {
            Query myQuery = this.entityManager.createNativeQuery(
                    "SELECT * FROM productos p WHERE p.prod_nombre = :nombre",
                    Producto.class);
            myQuery.setParameter("nombre", nombre);
            Producto producto = (Producto) myQuery.getSingleResult();
            return Optional.ofNullable(producto);
        } catch (NoResultException e) {
            return Optional.empty();
        }
    }

    @Override
    public List<Producto> readAllNative() {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM productos",
                Producto.class);
        return myQuery.getResultList();
    }

    @Override
    public Optional<Producto> readByNombreNamed(String nombre) {
        TypedQuery<Producto> miQuery = this.entityManager.createNamedQuery("Producto.buscarPorNombre", Producto.class);
        miQuery.setParameter("nombre", nombre);
        List<Producto> resultados = miQuery.getResultList();
        Producto producto = null;
        if (!resultados.isEmpty()) {
            producto = resultados.get(0);
        }
        return Optional.ofNullable(producto);
    }

    @Override
    public Optional<Producto> readByStockNamed(Integer stock) {
        TypedQuery<Producto> miQuery = this.entityManager.createNamedQuery("Producto.buscarPorStock", Producto.class);
        miQuery.setParameter("stock", stock);
        List<Producto> resultados = miQuery.getResultList();
        Producto producto = null;
        if (!resultados.isEmpty()) {
            producto = resultados.get(0);
        }
        return Optional.ofNullable(producto);
    }

    @Override
    public Optional<Producto> readByNombreNamedNative(String nombre) {
        TypedQuery<Producto> miQuery = this.entityManager.createNamedQuery("Producto.buscarPorNombreNamedNative", Producto.class);
        miQuery.setParameter("nombre", nombre);
        List<Producto> resultados = miQuery.getResultList();
        Producto producto = null;
        if (!resultados.isEmpty()) {
            producto = resultados.get(0);
        }
        return Optional.ofNullable(producto);
    }

    @Override
    public Optional<Producto> readByPrecioNamedNative(double precio) {
        TypedQuery<Producto> miQuery = this.entityManager.createNamedQuery("Producto.buscarPorPrecioNamedNative", Producto.class);
        miQuery.setParameter("precio", precio);
        List<Producto> resultados = miQuery.getResultList();
        Producto producto = null;
        if (!resultados.isEmpty()) {
            producto = resultados.get(0);
        }
        return Optional.ofNullable(producto);
    }
}
