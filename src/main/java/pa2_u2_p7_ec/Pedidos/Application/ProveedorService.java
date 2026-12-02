package pa2_u2_p7_ec.Pedidos.Application;


import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pa2_u2_p7_ec.Pedidos.Domain.Model.Proveedor;
import pa2_u2_p7_ec.Pedidos.Domain.Repository.ProveedorRepository;

@ApplicationScoped
@Transactional
public class ProveedorService {

    @Inject
    private ProveedorRepository pr;

    public void guardar(Proveedor proveedor) {
        this.pr.crear(proveedor);
    }

    public Proveedor buscarPorId(Integer id) {
        return this.pr.read(id);
    }

    public void actualizar(Proveedor proveedor) {
        this.pr.update(proveedor);
    }

    public void eliminar(Integer id) {
        this.pr.delete(id);
    }

    public Optional<Proveedor> buscarPorRuc(String ruc) {
        return this.pr.readByRuc(ruc);
    }

    public List<Proveedor> buscarTodos() {
        return this.pr.readAll();
    }

    // Native Query
    public Optional<Proveedor> buscarPorRucNative(String ruc) {
        return this.pr.readByRucNative(ruc);
    }

    public List<Proveedor> buscarTodosNative() {
        return this.pr.readAllNative();
    }

    // Named Queries
    public Optional<Proveedor> buscarPorRucNamed(String ruc) {
        return this.pr.readByRucNamed(ruc);
    }

    public Optional<Proveedor> buscarPorCiudadNamed(String ciudad) {
        return this.pr.readByCiudadNamed(ciudad);
    }

    // Named Native Queries
    public Optional<Proveedor> buscarPorRucNamedNative(String ruc) {
        return this.pr.readByRucNamedNative(ruc);
    }

    public Optional<Proveedor> buscarPorEmpresaNamedNative(String empresa) {
        return this.pr.readByEmpresaNamedNative(empresa);
    }
}
