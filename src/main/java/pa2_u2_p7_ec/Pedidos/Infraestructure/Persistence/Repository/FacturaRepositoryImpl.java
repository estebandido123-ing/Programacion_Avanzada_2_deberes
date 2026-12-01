package pa2_u2_p7_ec.Pedidos.Infraestructure.Persistence.Repository;


import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;
import pa2_u2_p7_ec.Pedidos.Domain.Model.Factura;
import pa2_u2_p7_ec.Pedidos.Domain.Repository.FacturaRepository;

@ApplicationScoped
public class FacturaRepositoryImpl implements FacturaRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void crear(Factura factura) {
        this.entityManager.persist(factura);
    }

    @Override
    public Factura read(Integer id) {
        return this.entityManager.find(Factura.class, id);
    }

    @Override
    public void update(Factura factura) {
        this.entityManager.merge(factura);
    }

    @Override
    public void delete(Integer id) {
        Factura factura = this.read(id);
        this.entityManager.remove(factura);
    }

    @Override
    public Optional<Factura> readByNumero(String numero) {
        try {
            TypedQuery<Factura> query = this.entityManager.createQuery(
                    "SELECT f FROM Factura f WHERE f.numero = :numeroVariable", Factura.class);
            query.setParameter("numeroVariable", numero);
            return Optional.of(query.getSingleResult());
        } catch (NoResultException e) {
            return Optional.empty();
        }
    }

    @Override
    public List<Factura> readAll() {
        TypedQuery<Factura> query = this.entityManager.createQuery("SELECT f FROM Factura f", Factura.class);
        return query.getResultList();
    }
}
