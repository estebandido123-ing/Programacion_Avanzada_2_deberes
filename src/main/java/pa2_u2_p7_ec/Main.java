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

        System.out.println("================ NAMED QUERIES ================");

        // 1. PEDIDO
        Optional<Pedido> pedidoPorNumero = this.pedidoService.buscarPorNumeroNamed("PED-001");
        if (pedidoPorNumero.isPresent()) {
            System.out.println("Pedido (Named por número): " + pedidoPorNumero.get());
        } else {
            System.out.println("No se encontró el pedido por número");
        }

        Optional<Pedido> pedidoPorProducto = this.pedidoService.buscarPorProductoNamed("Computadora2");
        if (pedidoPorProducto.isPresent()) {
            System.out.println("Pedido (Named por producto): " + pedidoPorProducto.get());
        } else {
            System.out.println("No se encontró el pedido por producto");
        }

        // 2. CLIENTE
        Optional<Cliente> clientePorCorreo = this.clienteService.buscarPorCorreoNamed("juan@correo.com");
        if (clientePorCorreo.isPresent()) {
            System.out.println("Cliente (Named por correo): " + clientePorCorreo.get());
        } else {
            System.out.println("No se encontró el cliente por correo");
        }

        Optional<Cliente> clientePorNombre = this.clienteService.buscarPorNombreNamed("Juan Perez");
        if (clientePorNombre.isPresent()) {
            System.out.println("Cliente (Named por nombre): " + clientePorNombre.get());
        } else {
            System.out.println("No se encontró el cliente por nombre");
        }

        // 3. PRODUCTO
        Optional<Producto> productoPorNombre = this.productoService.buscarPorNombreNamed("Laptop Asus");
        if (productoPorNombre.isPresent()) {
            System.out.println("Producto (Named por nombre): " + productoPorNombre.get());
        } else {
            System.out.println("No se encontró el producto por nombre");
        }

        Optional<Producto> productoPorStock = this.productoService.buscarPorStockNamed(15);
        if (productoPorStock.isPresent()) {
            System.out.println("Producto (Named por stock): " + productoPorStock.get());
        } else {
            System.out.println("No se encontró el producto por stock");
        }

        // 4. CATEGORIA
        Optional<Categoria> categoriaPorNombre = this.categoriaService.buscarPorNombreNamed("Tecnologia");
        if (categoriaPorNombre.isPresent()) {
            System.out.println("Categoria (Named por nombre): " + categoriaPorNombre.get());
        } else {
            System.out.println("No se encontró la categoría por nombre");
        }

        Optional<Categoria> categoriaPorDesc = this.categoriaService.buscarPorDescripcionNamed("Equipos de computo y accesorios");
        if (categoriaPorDesc.isPresent()) {
            System.out.println("Categoria (Named por descripción): " + categoriaPorDesc.get());
        } else {
            System.out.println("No se encontró la categoría por descripción");
        }

        // 5. PROVEEDOR
        Optional<Proveedor> proveedorPorRuc = this.proveedorService.buscarPorRucNamed("1790012345001");
        if (proveedorPorRuc.isPresent()) {
            System.out.println("Proveedor (Named por RUC): " + proveedorPorRuc.get());
        } else {
            System.out.println("No se encontró el proveedor por RUC");
        }

        Optional<Proveedor> proveedorPorCiudad = this.proveedorService.buscarPorCiudadNamed("Quito");
        if (proveedorPorCiudad.isPresent()) {
            System.out.println("Proveedor (Named por ciudad): " + proveedorPorCiudad.get());
        } else {
            System.out.println("No se encontró el proveedor por ciudad");
        }

        // 6. FACTURA
        Optional<Factura> facturaPorNumero = this.facturaService.buscarPorNumeroNamed("001-001-000001");
        if (facturaPorNumero.isPresent()) {
            System.out.println("Factura (Named por número): " + facturaPorNumero.get());
        } else {
            System.out.println("No se encontró la factura por número");
        }

        Optional<Factura> facturaPorTotal = this.facturaService.buscarPorTotalNamed(850.50);
        if (facturaPorTotal.isPresent()) {
            System.out.println("Factura (Named por total): " + facturaPorTotal.get());
        } else {
            System.out.println("No se encontró la factura por total");
        }

       return 0;
    }

}