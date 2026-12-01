package pa2_u2_p7_ec;
import java.time.LocalDateTime;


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
        // ======================== 1. PEDIDO (Original) ========================
        // Create (Insert)
        Pedido p1 = new Pedido();
        p1.setProducto("Producto de prueba");
        p1.setPrecio(1.1);
        p1.setFecha(LocalDateTime.now());
        this.pedidoService.guaradar(p1);

        // Read (Buscar)
        Pedido pedido = this.pedidoService.buscarPorId(p1.getId());
        System.out.println("Pedido encontrado: " + pedido);

        // Update (Actualizar)
        System.out.println("Actualizando pedido");
        pedido.setPrecio(200.0);
        this.pedidoService.actualizar(pedido);
        Pedido pedido2 = this.pedidoService.buscarPorId(p1.getId());
        System.out.println("Pedido actualizado: " + pedido2);

        // Delete (Eliminar)
        this.pedidoService.eliminar(p1.getId());

        // ======================== 2. CLIENTE ========================
        // Create (Insert)
        Cliente c1 = new Cliente();
        c1.setNombre("Juan Perez");
        c1.setCorreo("juan@correo.com");
        c1.setTelefono("0991234567");
        this.clienteService.guardar(c1);

        // Read (Buscar)
        Cliente cliente = this.clienteService.buscarPorId(c1.getId());
        System.out.println("Cliente encontrado: " + cliente);

        // Update (Actualizar)
        System.out.println("Actualizando cliente");
        cliente.setTelefono("0987654321");
        this.clienteService.actualizar(cliente);
        Cliente cliente2 = this.clienteService.buscarPorId(c1.getId());
        System.out.println("Cliente actualizado: " + cliente2);

        // Delete (Eliminar)
        this.clienteService.eliminar(c1.getId());

        // ======================== 3. PRODUCTO ========================
        // Create (Insert)
        Producto prod1 = new Producto();
        prod1.setNombre("Laptop Asus");
        prod1.setPrecio(850.50);
        prod1.setStock(15);
        this.productoService.guardar(prod1);

        // Read (Buscar)
        Producto producto = this.productoService.buscarPorId(prod1.getId());
        System.out.println("Producto encontrado: " + producto);

        // Update (Actualizar)
        System.out.println("Actualizando producto");
        producto.setPrecio(799.99);
        producto.setStock(10);
        this.productoService.actualizar(producto);
        Producto producto2 = this.productoService.buscarPorId(prod1.getId());
        System.out.println("Producto actualizado: " + producto2);

        // Delete (Eliminar)
        this.productoService.eliminar(prod1.getId());

        // ======================== 4. CATEGORIA ========================
        // Create (Insert)
        Categoria cat1 = new Categoria();
        cat1.setNombre("Tecnologia");
        cat1.setDescripcion("Equipos de computo y accesorios");
        this.categoriaService.guardar(cat1);

        // Read (Buscar)
        Categoria categoria = this.categoriaService.buscarPorId(cat1.getId());
        System.out.println("Categoria encontrada: " + categoria);

        // Update (Actualizar)
        System.out.println("Actualizando categoria");
        categoria.setDescripcion("Computadoras, periféricos y redes");
        this.categoriaService.actualizar(categoria);
        Categoria categoria2 = this.categoriaService.buscarPorId(cat1.getId());
        System.out.println("Categoria actualizada: " + categoria2);

        // Delete (Eliminar)
        this.categoriaService.eliminar(cat1.getId());

        // ======================== 5. PROVEEDOR ========================
        // Create (Insert)
        Proveedor prov1 = new Proveedor();
        prov1.setEmpresa("Importadora Tech S.A.");
        prov1.setRuc("1790012345001");
        prov1.setCiudad("Quito");
        this.proveedorService.guardar(prov1);

        // Read (Buscar)
        Proveedor proveedor = this.proveedorService.buscarPorId(prov1.getId());
        System.out.println("Proveedor encontrado: " + proveedor);

        // Update (Actualizar)
        System.out.println("Actualizando proveedor");
        proveedor.setCiudad("Guayaquil");
        this.proveedorService.actualizar(proveedor);
        Proveedor proveedor2 = this.proveedorService.buscarPorId(prov1.getId());
        System.out.println("Proveedor actualizado: " + proveedor2);

        // Delete (Eliminar)
        this.proveedorService.eliminar(prov1.getId());

        // ======================== 6. FACTURA ========================
        // Create (Insert)
        Factura f1 = new Factura();
        f1.setNumero("001-001-000001");
        f1.setTotal(850.50);
        f1.setFecha(LocalDateTime.now());
        this.facturaService.guardar(f1);

        // Read (Buscar)
        Factura factura = this.facturaService.buscarPorId(f1.getId());
        System.out.println("Factura encontrada: " + factura);

        // Update (Actualizar)
        System.out.println("Actualizando factura");
        factura.setTotal(952.56);
        this.facturaService.actualizar(factura);
        Factura factura2 = this.facturaService.buscarPorId(f1.getId());
        System.out.println("Factura actualizada: " + factura2);

        // Delete (Eliminar)
        this.facturaService.eliminar(f1.getId());

        System.out.println("CRUD completo ejecutado para todas las entidades.");

       return 0;
    }

}