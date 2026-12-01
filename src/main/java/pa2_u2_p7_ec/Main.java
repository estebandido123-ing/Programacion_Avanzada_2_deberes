package pa2_u2_p7_ec;
import java.time.LocalDateTime;
import java.util.Optional;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import pa2_u2_p7_ec.Pedidos.Application.CategoriaService;
import pa2_u2_p7_ec.Pedidos.Application.ClienteService;
import pa2_u2_p7_ec.Pedidos.Application.FacturaService;
import pa2_u2_p7_ec.Pedidos.Application.PedidoService;
import pa2_u2_p7_ec.Pedidos.Application.ProductoService;
import pa2_u2_p7_ec.Pedidos.Application.ProveedorService;
import pa2_u2_p7_ec.Pedidos.Domain.Model.Categoria;
import pa2_u2_p7_ec.Pedidos.Domain.Model.Cliente;
import pa2_u2_p7_ec.Pedidos.Domain.Model.Factura;
import pa2_u2_p7_ec.Pedidos.Domain.Model.Pedido;
import pa2_u2_p7_ec.Pedidos.Domain.Model.Producto;
import pa2_u2_p7_ec.Pedidos.Domain.Model.Proveedor;

@QuarkusMain 
public class Main implements QuarkusApplication{

    
    @Inject
    private PedidoService pedidoService;

    @Inject
    private ClienteService clienteService;

    @Inject
    private ProductoService productoService;

    @Inject
    private CategoriaService categoriaService;

    @Inject
    private ProveedorService proveedorService;

    @Inject
    private FacturaService facturaService;


    public static void main(String[] args){
        Quarkus.run(Main.class,args);
    }


    @Override
    public int run(String... args) throws Exception {

        System.out.println("Hello Quarkus!");
        // 1. PEDIDO
        Optional<Pedido> pedido = Optional.ofNullable(this.pedidoService.buscarPorId(100));
        if (pedido.isPresent()) {
            System.out.println("Pedido encontrado: " + pedido.get());
        } else {
            System.out.println("Pedido no encontrado");
        }

        Optional<Pedido> pedidoByNumber = this.pedidoService.buscarPorNumero("PED-0001");
        if (pedidoByNumber.isPresent()) {
            System.out.println("Pedido encontrado por número: " + pedidoByNumber.get());
        } else {
            System.out.println("Pedido no encontrado por número");
        }

        // 2. CLIENTE
        Optional<Cliente> cliente = Optional.ofNullable(this.clienteService.buscarPorId(1));
        if (cliente.isPresent()) {
            System.out.println("Cliente encontrado: " + cliente.get());
        } else {
            System.out.println("Cliente no encontrado");
        }

        Optional<Cliente> clienteByCorreo = this.clienteService.buscarPorCorreo("juan@correo.com");
        if (clienteByCorreo.isPresent()) {
            System.out.println("Cliente encontrado por correo: " + clienteByCorreo.get());
        } else {
            System.out.println("Cliente no encontrado por correo");
        }

        // 3. PRODUCTO
        Optional<Producto> producto = Optional.ofNullable(this.productoService.buscarPorId(1));
        if (producto.isPresent()) {
            System.out.println("Producto encontrado: " + producto.get());
        } else {
            System.out.println("Producto no encontrado");
        }

        Optional<Producto> productoByNombre = this.productoService.buscarPorNombre("Laptop Asus");
        if (productoByNombre.isPresent()) {
            System.out.println("Producto encontrado por nombre: " + productoByNombre.get());
        } else {
            System.out.println("Producto no encontrado por nombre");
        }

        // 4. CATEGORIA
        Optional<Categoria> categoria = Optional.ofNullable(this.categoriaService.buscarPorId(1));
        if (categoria.isPresent()) {
            System.out.println("Categoria encontrada: " + categoria.get());
        } else {
            System.out.println("Categoria no encontrada");
        }

        Optional<Categoria> categoriaByNombre = this.categoriaService.buscarPorNombre("Tecnologia");
        if (categoriaByNombre.isPresent()) {
            System.out.println("Categoria encontrada por nombre: " + categoriaByNombre.get());
        } else {
            System.out.println("Categoria no encontrada por nombre");
        }

        // 5. PROVEEDOR
        Optional<Proveedor> proveedor = Optional.ofNullable(this.proveedorService.buscarPorId(1));
        if (proveedor.isPresent()) {
            System.out.println("Proveedor encontrado: " + proveedor.get());
        } else {
            System.out.println("Proveedor no encontrado");
        }

        Optional<Proveedor> proveedorByRuc = this.proveedorService.buscarPorRuc("1790012345001");
        if (proveedorByRuc.isPresent()) {
            System.out.println("Proveedor encontrado por RUC: " + proveedorByRuc.get());
        } else {
            System.out.println("Proveedor no encontrado por RUC");
        }

        // 6. FACTURA
        Optional<Factura> factura = Optional.ofNullable(this.facturaService.buscarPorId(1));
        if (factura.isPresent()) {
            System.out.println("Factura encontrada: " + factura.get());
        } else {
            System.out.println("Factura no encontrada");
        }

        Optional<Factura> facturaByNumero = this.facturaService.buscarPorNumero("001-001-000001");
        if (facturaByNumero.isPresent()) {
            System.out.println("Factura encontrada por número: " + facturaByNumero.get());
        } else {
            System.out.println("Factura no encontrada por número");
        }

       return 0;
    }

}