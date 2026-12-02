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

        if (this.clienteService.buscarPorCorreoNative("juan@correo.com").isEmpty()) {
            Cliente c1 = new Cliente();
            c1.setNombre("Juan Perez");
            c1.setCorreo("juan@correo.com");
            c1.setTelefono("0991234567");
            this.clienteService.guardar(c1);
        }

        if (this.productoService.buscarPorNombreNative("Laptop Asus").isEmpty()) {
            Producto prod1 = new Producto();
            prod1.setNombre("Laptop Asus");
            prod1.setPrecio(850.50);
            prod1.setStock(15);
            this.productoService.guardar(prod1);
        }

        if (this.categoriaService.buscarPorNombreNative("Tecnologia").isEmpty()) {
            Categoria cat1 = new Categoria();
            cat1.setNombre("Tecnologia");
            cat1.setDescripcion("Equipos de computo y accesorios");
            this.categoriaService.guardar(cat1);
        }

        if (this.proveedorService.buscarPorRucNative("1790012345001").isEmpty()) {
            Proveedor prov1 = new Proveedor();
            prov1.setEmpresa("Importadora Tech S.A.");
            prov1.setRuc("1790012345001");
            prov1.setCiudad("Quito");
            this.proveedorService.guardar(prov1);
        }

        if (this.facturaService.buscarPorNumeroNative("001-001-000001").isEmpty()) {
            Factura f1 = new Factura();
            f1.setNumero("001-001-000001");
            f1.setTotal(850.50);
            f1.setFecha(LocalDateTime.now());
            this.facturaService.guardar(f1);
        }
        
        
        System.out.println("\n================ PRUEBAS NATIVE QUERY ================");

        // 1. Cliente
        Optional<Cliente> clienteNative = this.clienteService.buscarPorCorreoNative("juan@correo.com");
        clienteNative.ifPresent(c -> System.out.println("Cliente Native: " + c));
        List<Cliente> clientesNative = this.clienteService.buscarTodosNative();
        System.out.println("Todos los Clientes Native: " + clientesNative);

        // 2. Producto
        Optional<Producto> productoNative = this.productoService.buscarPorNombreNative("Laptop Asus");
        productoNative.ifPresent(p -> System.out.println("Producto Native: " + p));
        List<Producto> productosNative = this.productoService.buscarTodosNative();
        System.out.println("Todos los Productos Native: " + productosNative);

        // 3. Categoria
        Optional<Categoria> categoriaNative = this.categoriaService.buscarPorNombreNative("Tecnologia");
        categoriaNative.ifPresent(cat -> System.out.println("Categoria Native: " + cat));
        List<Categoria> categoriasNative = this.categoriaService.buscarTodosNative();
        System.out.println("Todas las Categorias Native: " + categoriasNative);

        // 4. Proveedor
        Optional<Proveedor> proveedorNative = this.proveedorService.buscarPorRucNative("1790012345001");
        proveedorNative.ifPresent(prov -> System.out.println("Proveedor Native: " + prov));
        List<Proveedor> proveedoresNative = this.proveedorService.buscarTodosNative();
        System.out.println("Todos los Proveedores Native: " + proveedoresNative);

        // 5. Factura
        Optional<Factura> facturaNative = this.facturaService.buscarPorNumeroNative("001-001-000001");
        facturaNative.ifPresent(f -> System.out.println("Factura Native: " + f));
        List<Factura> facturasNative = this.facturaService.buscarTodosNative();
        System.out.println("Todas las Facturas Native: " + facturasNative);

       return 0;
    }

}