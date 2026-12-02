package pa2_u2_p7_ec.Pedidos.Infraestructure.Persistence.Repository;


import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import pa2_u2_p7_ec.Pedidos.Domain.Model.Proveedor;
import pa2_u2_p7_ec.Pedidos.Domain.Repository.ProveedorRepository;

@ApplicationScoped
public class ProveedorRepositoryImpl implements ProveedorRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void crear(Proveedor proveedor) {
        this.entityManager.persist(proveedor);
    }

    @Override
    public Proveedor read(Integer id) {
        return this.entityManager.find(Proveedor.class, id);
    }

    @Override
    public void update(Proveedor proveedor) {
        this.entityManager.merge(proveedor);
    }

    @Override
    public void delete(Integer id) {
        Proveedor proveedor = this.read(id);
        this.entityManager.remove(proveedor);
    }

    @Override
    public Optional<Proveedor> readByRuc(String ruc) {
        try {
            TypedQuery<Proveedor> query = this.entityManager.createQuery(
                    "SELECT p FROM Proveedor p WHERE p.ruc = :rucVariable", Proveedor.class);
            query.setParameter("rucVariable", ruc);
            return Optional.of(query.getSingleResult());
        } catch (NoResultException e) {
            return Optional.empty();
        }
    }

    @Override
    public List<Proveedor> readAll() {
        TypedQuery<Proveedor> query = this.entityManager.createQuery("SELECT p FROM Proveedor p", Proveedor.class);
        return query.getResultList();
    }

    @Override
    public Optional<Proveedor> readByRucNative(String ruc) {
        try {
            Query myQuery = this.entityManager.createNativeQuery(
                    "SELECT * FROM proveedores p WHERE p.prov_ruc = :ruc",
                    Proveedor.class);
            myQuery.setParameter("ruc", ruc);
            Proveedor proveedor = (Proveedor) myQuery.getSingleResult();
            return Optional.ofNullable(proveedor);
        } catch (NoResultException e) {
            return Optional.empty();
        }
    }

    @Override
    public List<Proveedor> readAllNative() {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM proveedores",
                Proveedor.class);
        return myQuery.getResultList();
    }

    @Override
    public Optional<Proveedor> readByRucNamed(String ruc) {
        TypedQuery<Proveedor> miQuery = this.entityManager.createNamedQuery("Proveedor.buscarPorRuc", Proveedor.class);
        miQuery.setParameter("ruc", ruc);
        List<Proveedor> resultados = miQuery.getResultList();
        Proveedor proveedor = null;
        if (!resultados.isEmpty()) {
            proveedor = resultados.get(0);
        }
        return Optional.ofNullable(proveedor);
    }

    @Override
    public Optional<Proveedor> readByCiudadNamed(String ciudad) {
        TypedQuery<Proveedor> miQuery = this.entityManager.createNamedQuery("Proveedor.buscarPorCiudad", Proveedor.class);
        miQuery.setParameter("ciudad", ciudad);
        List<Proveedor> resultados = miQuery.getResultList();
        Proveedor proveedor = null;
        if (!resultados.isEmpty()) {
            proveedor = resultados.get(0);
        }
        return Optional.ofNullable(proveedor);
    }

    @Override
    public Optional<Proveedor> readByRucNamedNative(String ruc) {
        TypedQuery<Proveedor> miQuery = this.entityManager.createNamedQuery("Proveedor.buscarPorRucNamedNative", Proveedor.class);
        miQuery.setParameter("ruc", ruc);
        List<Proveedor> resultados = miQuery.getResultList();
        Proveedor proveedor = null;
        if (!resultados.isEmpty()) {
            proveedor = resultados.get(0);
        }
        return Optional.ofNullable(proveedor);
    }

    @Override
    public Optional<Proveedor> readByEmpresaNamedNative(String empresa) {
        TypedQuery<Proveedor> miQuery = this.entityManager.createNamedQuery("Proveedor.buscarPorEmpresaNamedNative", Proveedor.class);
        miQuery.setParameter("empresa", empresa);
        List<Proveedor> resultados = miQuery.getResultList();
        Proveedor proveedor = null;
        if (!resultados.isEmpty()) {
            proveedor = resultados.get(0);
        }
        return Optional.ofNullable(proveedor);
    }
}