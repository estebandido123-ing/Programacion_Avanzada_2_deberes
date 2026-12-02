package pa2_u2_p7_ec.Pedidos.Application;


import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pa2_u2_p7_ec.Pedidos.Domain.Model.Categoria;
import pa2_u2_p7_ec.Pedidos.Domain.Repository.CategoriaRepository;

@ApplicationScoped
@Transactional
public class CategoriaService {

    @Inject
    private CategoriaRepository cr;

    public void guardar(Categoria categoria) {
        this.cr.crear(categoria);
    }

    public Categoria buscarPorId(Integer id) {
        return this.cr.read(id);
    }

    public void actualizar(Categoria categoria) {
        this.cr.update(categoria);
    }

    public void eliminar(Integer id) {
        this.cr.delete(id);
    }

    public Optional<Categoria> buscarPorNombre(String nombre) {
        return this.cr.readByNombre(nombre);
    }

    public List<Categoria> buscarTodos() {
        return this.cr.readAll();
    }

    // Native Query
    public Optional<Categoria> buscarPorNombreNative(String nombre) {
        return this.cr.readByNombreNative(nombre);
    }

    public List<Categoria> buscarTodosNative() {
        return this.cr.readAllNative();
    }

    // Named Queries
    public Optional<Categoria> buscarPorNombreNamed(String nombre) {
        return this.cr.readByNombreNamed(nombre);
    }

    public Optional<Categoria> buscarPorDescripcionNamed(String descripcion) {
        return this.cr.readByDescripcionNamed(descripcion);
    }

    // Named Native Queries
    public Optional<Categoria> buscarPorNombreNamedNative(String nombre) {
        return this.cr.readByNombreNamedNative(nombre);
    }

    public Optional<Categoria> buscarPorDescripcionNamedNative(String descripcion) {
        return this.cr.readByDescripcionNamedNative(descripcion);
    }
}
