package pa2_u2_p7_ec.Pedidos.Domain.Repository;

import java.util.List;
import java.util.Optional;

import pa2_u2_p7_ec.Pedidos.Domain.Model.Proveedor;

public interface ProveedorRepository {

    public void crear(Proveedor proveedor);

    public Proveedor read(Integer id);

    public void update(Proveedor proveedor);

    public void delete(Integer id);

    public Optional<Proveedor> readByRuc(String ruc);

    public List<Proveedor> readAll();

    // Native Query
    public Optional<Proveedor> readByRucNative(String ruc);

    public List<Proveedor> readAllNative();

    // Named Queries
    public Optional<Proveedor> readByRucNamed(String ruc);

    public Optional<Proveedor> readByCiudadNamed(String ciudad);

    // Named Native Queries
    public Optional<Proveedor> readByRucNamedNative(String ruc);

    public Optional<Proveedor> readByEmpresaNamedNative(String empresa);
}
