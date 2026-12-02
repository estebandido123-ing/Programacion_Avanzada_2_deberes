package pa2_u2_p7_ec.Pedidos.Application;


import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pa2_u2_p7_ec.Pedidos.Domain.Model.Cliente;
import pa2_u2_p7_ec.Pedidos.Domain.Repository.ClienteRepository;

@ApplicationScoped
@Transactional
public class ClienteService {

    @Inject
    private ClienteRepository cr;

    public void guardar(Cliente cliente) {
        this.cr.crear(cliente);
    }

    public Cliente buscarPorId(Integer id) {
        return this.cr.read(id);
    }

    public void actualizar(Cliente cliente) {
        this.cr.update(cliente);
    }

    public void eliminar(Integer id) {
        this.cr.delete(id);
    }

    public Optional<Cliente> buscarPorCorreo(String correo) {
        return this.cr.readByCorreo(correo);
    }

    public List<Cliente> buscarTodos() {
        return this.cr.readAll();
    }

    // Native Query
    public Optional<Cliente> buscarPorCorreoNative(String correo) {
        return this.cr.readByCorreoNative(correo);
    }

    public List<Cliente> buscarTodosNative() {
        return this.cr.readAllNative();
    }

    // Named Queries
    public Optional<Cliente> buscarPorCorreoNamed(String correo) {
        return this.cr.readByCorreoNamed(correo);
    }

    public Optional<Cliente> buscarPorNombreNamed(String nombre) {
        return this.cr.readByNombreNamed(nombre);
    }

    // Named Native Queries
    public Optional<Cliente> buscarPorCorreoNamedNative(String correo) {
        return this.cr.readByCorreoNamedNative(correo);
    }

    public Optional<Cliente> buscarPorNombreNamedNative(String nombre) {
        return this.cr.readByNombreNamedNative(nombre);
    }
}
