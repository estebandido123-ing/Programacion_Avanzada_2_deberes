package pa2_u2_p7_ec;
import java.time.LocalDateTime;
import java.util.List;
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

        
        
        
        // ======================== NAMED NATIVE QUERIES ========================
        // 1. Cliente
        Optional<Cliente> clienteCorreoNN = this.clienteService.buscarPorCorreoNamedNative("juan@correo.com");
        System.out.println(clienteCorreoNN.isPresent() ? "Cliente (Correo NamedNative): " + clienteCorreoNN.get() : "No se encontró cliente por correo");

        Optional<Cliente> clienteNombreNN = this.clienteService.buscarPorNombreNamedNative("Juan Perez");
        System.out.println(clienteNombreNN.isPresent() ? "Cliente (Nombre NamedNative): " + clienteNombreNN.get() : "No se encontró cliente por nombre");

        // 2. Producto
        Optional<Producto> productoNombreNN = this.productoService.buscarPorNombreNamedNative("Laptop Asus");
        System.out.println(productoNombreNN.isPresent() ? "Producto (Nombre NamedNative): " + productoNombreNN.get() : "No se encontró producto por nombre");

        Optional<Producto> productoPrecioNN = this.productoService.buscarPorPrecioNamedNative(850.50);
        System.out.println(productoPrecioNN.isPresent() ? "Producto (Precio NamedNative): " + productoPrecioNN.get() : "No se encontró producto por precio");

        // 3. Categoria
        Optional<Categoria> categoriaNombreNN = this.categoriaService.buscarPorNombreNamedNative("Tecnologia");
        System.out.println(categoriaNombreNN.isPresent() ? "Categoria (Nombre NamedNative): " + categoriaNombreNN.get() : "No se encontró categoria por nombre");

        Optional<Categoria> categoriaDescNN = this.categoriaService.buscarPorDescripcionNamedNative("Equipos de computo y accesorios");
        System.out.println(categoriaDescNN.isPresent() ? "Categoria (Descripcion NamedNative): " + categoriaDescNN.get() : "No se encontró categoria por descripcion");

        // 4. Proveedor
        Optional<Proveedor> proveedorRucNN = this.proveedorService.buscarPorRucNamedNative("1790012345001");
        System.out.println(proveedorRucNN.isPresent() ? "Proveedor (RUC NamedNative): " + proveedorRucNN.get() : "No se encontró proveedor por RUC");

        Optional<Proveedor> proveedorEmpresaNN = this.proveedorService.buscarPorEmpresaNamedNative("Importadora Tech S.A.");
        System.out.println(proveedorEmpresaNN.isPresent() ? "Proveedor (Empresa NamedNative): " + proveedorEmpresaNN.get() : "No se encontró proveedor por empresa");

        // 5. Factura
        Optional<Factura> facturaNumNN = this.facturaService.buscarPorNumeroNamedNative("001-001-000001");
        System.out.println(facturaNumNN.isPresent() ? "Factura (Numero NamedNative): " + facturaNumNN.get() : "No se encontró factura por numero");

        Optional<Factura> facturaTotalNN = this.facturaService.buscarPorTotalNamedNative(850.50);
        System.out.println(facturaTotalNN.isPresent() ? "Factura (Total NamedNative): " + facturaTotalNN.get() : "No se encontró factura por total");

       return 0;
    }

}