package pa2_u2_p7_ec.Pedidos.Domain.Repository;

import pa2_u2_p7_ec.Pedidos.Domain.Model.Cliente;
import java.util.List;
import java.util.Optional;

public interface ClienteRepository {

    public void crear(Cliente cliente);

    public Cliente read(Integer id);

    public void update(Cliente cliente);

    public void delete(Integer id);

    public Optional<Cliente> readByCorreo(String correo);

    public List<Cliente> readAll();

    // Native Query
    public Optional<Cliente> readByCorreoNative(String correo);

    public List<Cliente> readAllNative();

    // Named Queries
    public Optional<Cliente> readByCorreoNamed(String correo);

    public Optional<Cliente> readByNombreNamed(String nombre);

    // Named Native Queries
    public Optional<Cliente> readByCorreoNamedNative(String correo);

    public Optional<Cliente> readByNombreNamedNative(String nombre);
}
