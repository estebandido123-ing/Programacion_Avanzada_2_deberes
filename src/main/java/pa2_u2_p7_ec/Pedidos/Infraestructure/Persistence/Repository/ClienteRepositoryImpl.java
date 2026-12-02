package pa2_u2_p7_ec.Pedidos.Infraestructure.Persistence.Repository;


import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import pa2_u2_p7_ec.Pedidos.Domain.Model.Cliente;
import pa2_u2_p7_ec.Pedidos.Domain.Repository.ClienteRepository;

@ApplicationScoped
public class ClienteRepositoryImpl implements ClienteRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void crear(Cliente cliente) {
        this.entityManager.persist(cliente);
    }

    @Override
    public Cliente read(Integer id) {
        return this.entityManager.find(Cliente.class, id);
    }

    @Override
    public void update(Cliente cliente) {
        this.entityManager.merge(cliente);
    }

    @Override
    public void delete(Integer id) {
        Cliente cliente = this.read(id);
        this.entityManager.remove(cliente);
    }

    @Override
    public Optional<Cliente> readByCorreo(String correo) {
        try {
            TypedQuery<Cliente> query = this.entityManager.createQuery(
                    "SELECT c FROM Cliente c WHERE c.correo = :correoVariable", Cliente.class);
            query.setParameter("correoVariable", correo);
            return Optional.of(query.getSingleResult());
        } catch (NoResultException e) {
            return Optional.empty();
        }
    }

    @Override
    public List<Cliente> readAll() {
        TypedQuery<Cliente> query = this.entityManager.createQuery("SELECT c FROM Cliente c", Cliente.class);
        return query.getResultList();
    }

    @Override
    public Optional<Cliente> readByCorreoNative(String correo) {
        try {
            Query myQuery = this.entityManager.createNativeQuery(
                    "SELECT * FROM clientes c WHERE c.clie_correo = :correo",
                    Cliente.class);
            myQuery.setParameter("correo", correo);
            Cliente cliente = (Cliente) myQuery.getSingleResult();
            return Optional.ofNullable(cliente);
        } catch (NoResultException e) {
            return Optional.empty();
        }
    }

    @Override
    public List<Cliente> readAllNative() {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM clientes",
                Cliente.class);
        return myQuery.getResultList();
    }

    @Override
    public Optional<Cliente> readByCorreoNamed(String correo) {
        TypedQuery<Cliente> miQuery = this.entityManager.createNamedQuery("Cliente.buscarPorCorreo", Cliente.class);
        miQuery.setParameter("correo", correo);
        List<Cliente> resultados = miQuery.getResultList();
        Cliente cliente = null;
        if (!resultados.isEmpty()) {
            cliente = resultados.get(0);
        }
        return Optional.ofNullable(cliente);
    }

    @Override
    public Optional<Cliente> readByNombreNamed(String nombre) {
        TypedQuery<Cliente> miQuery = this.entityManager.createNamedQuery("Cliente.buscarPorNombre", Cliente.class);
        miQuery.setParameter("nombre", nombre);
        List<Cliente> resultados = miQuery.getResultList();
        Cliente cliente = null;
        if (!resultados.isEmpty()) {
            cliente = resultados.get(0);
        }
        return Optional.ofNullable(cliente);
    }

    @Override
    public Optional<Cliente> readByCorreoNamedNative(String correo) {
        TypedQuery<Cliente> miQuery = this.entityManager.createNamedQuery("Cliente.buscarPorCorreoNamedNative", Cliente.class);
        miQuery.setParameter("correo", correo);
        List<Cliente> resultados = miQuery.getResultList();
        Cliente cliente = null;
        if (!resultados.isEmpty()) {
            cliente = resultados.get(0);
        }
        return Optional.ofNullable(cliente);
    }

    @Override
    public Optional<Cliente> readByNombreNamedNative(String nombre) {
        TypedQuery<Cliente> miQuery = this.entityManager.createNamedQuery("Cliente.buscarPorNombreNamedNative", Cliente.class);
        miQuery.setParameter("nombre", nombre);
        List<Cliente> resultados = miQuery.getResultList();
        Cliente cliente = null;
        if (!resultados.isEmpty()) {
            cliente = resultados.get(0);
        }
        return Optional.ofNullable(cliente);
    }
}
