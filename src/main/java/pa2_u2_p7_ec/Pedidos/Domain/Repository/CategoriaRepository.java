package pa2_u2_p7_ec.Pedidos.Domain.Repository;

import java.util.List;
import java.util.Optional;

import pa2_u2_p7_ec.Pedidos.Domain.Model.Categoria;

public interface CategoriaRepository {

    public void crear(Categoria categoria);

    public Categoria read(Integer id);

    public void update(Categoria categoria);

    public void delete(Integer id);

    public Optional<Categoria> readByNombre(String nombre);

    public List<Categoria> readAll();

    // Native Query
    public Optional<Categoria> readByNombreNative(String nombre);

    public List<Categoria> readAllNative();

    // Named Queries
    public Optional<Categoria> readByNombreNamed(String nombre);

    public Optional<Categoria> readByDescripcionNamed(String descripcion);

    // Named Native Queries
    public Optional<Categoria> readByNombreNamedNative(String nombre);

    public Optional<Categoria> readByDescripcionNamedNative(String descripcion);
}

