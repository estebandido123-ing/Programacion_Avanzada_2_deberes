package pa2_u2_p7_ec.Pedidos.Application;

import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pa2_u2_p7_ec.Pedidos.Domain.Model.Pedido;
import pa2_u2_p7_ec.Pedidos.Domain.Repository.PedidoRepository;

@ApplicationScoped 
@Transactional 
public class PedidoService {

    @Inject 
    private PedidoRepository pr;

    public void guaradar(Pedido pedido){
        this.pr.crear(pedido);
    }
    
    public Pedido buscarPorId(Integer id){
        return this.pr.read(id);
    }

    public void actualizar(Pedido pedido){
        this.pr.update(pedido);
    }

    public void  eliminar(Integer id){
        this.pr.delete(id);
    }

    public Optional<Pedido> buscarPorNumero(String numero){
        return this.pr.readByNumero(numero);
    }

    public List<Pedido> buscarTodos(){
        return this.pr.readAll();
    }

    public Optional<Pedido> buscarPorNumeroNamed(String numero) {
        return this.pr.readByNumberNamed(numero);
    }

    public Optional<Pedido> buscarPorProductoNamed(String producto) {
        return this.pr.readByProductoNamed(producto);
    }

    public Optional<Pedido> buscarPorNumeroNamedNative(String numero) {
        return this.pr.readByNumberNamedNative(numero);
    }

    public Optional<Pedido> buscarPorProductoNamedNative(String producto) {
        return this.pr.readByProductNamedNative(producto);
    }

}