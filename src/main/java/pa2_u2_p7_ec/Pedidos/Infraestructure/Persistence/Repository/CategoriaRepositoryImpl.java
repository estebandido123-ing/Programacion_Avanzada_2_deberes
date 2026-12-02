package pa2_u2_p7_ec.Pedidos.Infraestructure.Persistence.Repository;


import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import pa2_u2_p7_ec.Pedidos.Domain.Model.Categoria;
import pa2_u2_p7_ec.Pedidos.Domain.Repository.CategoriaRepository;

@ApplicationScoped
public class CategoriaRepositoryImpl implements CategoriaRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void crear(Categoria categoria) {
        this.entityManager.persist(categoria);
    }

    @Override
    public Categoria read(Integer id) {
        return this.entityManager.find(Categoria.class, id);
    }

    @Override
    public void update(Categoria categoria) {
        this.entityManager.merge(categoria);
    }

    @Override
    public void delete(Integer id) {
        Categoria categoria = this.read(id);
        this.entityManager.remove(categoria);
    }

    @Override
    public Optional<Categoria> readByNombre(String nombre) {
        try {
            TypedQuery<Categoria> query = this.entityManager.createQuery(
                    "SELECT c FROM Categoria c WHERE c.nombre = :nombreVariable", Categoria.class);
            query.setParameter("nombreVariable", nombre);
            return Optional.of(query.getSingleResult());
        } catch (NoResultException e) {
            return Optional.empty();
        }
    }

    @Override
    public List<Categoria> readAll() {
        TypedQuery<Categoria> query = this.entityManager.createQuery("SELECT c FROM Categoria c", Categoria.class);
        return query.getResultList();
    }

    @Override
    public Optional<Categoria> readByNombreNative(String nombre) {
        try {
            Query myQuery = this.entityManager.createNativeQuery(
                    "SELECT * FROM categorias c WHERE c.catg_nombre = :nombre",
                    Categoria.class);
            myQuery.setParameter("nombre", nombre);
            Categoria categoria = (Categoria) myQuery.getSingleResult();
            return Optional.ofNullable(categoria);
        } catch (NoResultException e) {
            return Optional.empty();
        }
    }

    @Override
    public List<Categoria> readAllNative() {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM categorias",
                Categoria.class);
        return myQuery.getResultList();
    }

    @Override
    public Optional<Categoria> readByNombreNamed(String nombre) {
        TypedQuery<Categoria> miQuery = this.entityManager.createNamedQuery("Categoria.buscarPorNombre", Categoria.class);
        miQuery.setParameter("nombre", nombre);
        List<Categoria> resultados = miQuery.getResultList();
        Categoria categoria = null;
        if (!resultados.isEmpty()) {
            categoria = resultados.get(0);
        }
        return Optional.ofNullable(categoria);
    }

    @Override
    public Optional<Categoria> readByDescripcionNamed(String descripcion) {
        TypedQuery<Categoria> miQuery = this.entityManager.createNamedQuery("Categoria.buscarPorDescripcion", Categoria.class);
        miQuery.setParameter("descripcion", descripcion);
        List<Categoria> resultados = miQuery.getResultList();
        Categoria categoria = null;
        if (!resultados.isEmpty()) {
            categoria = resultados.get(0);
        }
        return Optional.ofNullable(categoria);
    }

    @Override
    public Optional<Categoria> readByNombreNamedNative(String nombre) {
        TypedQuery<Categoria> miQuery = this.entityManager.createNamedQuery("Categoria.buscarPorNombreNamedNative", Categoria.class);
        miQuery.setParameter("nombre", nombre);
        List<Categoria> resultados = miQuery.getResultList();
        Categoria categoria = null;
        if (!resultados.isEmpty()) {
            categoria = resultados.get(0);
        }
        return Optional.ofNullable(categoria);
    }

    @Override
    public Optional<Categoria> readByDescripcionNamedNative(String descripcion) {
        TypedQuery<Categoria> miQuery = this.entityManager.createNamedQuery("Categoria.buscarPorDescripcionNamedNative", Categoria.class);
        miQuery.setParameter("descripcion", descripcion);
        List<Categoria> resultados = miQuery.getResultList();
        Categoria categoria = null;
        if (!resultados.isEmpty()) {
            categoria = resultados.get(0);
        }
        return Optional.ofNullable(categoria);
    }
    
}
