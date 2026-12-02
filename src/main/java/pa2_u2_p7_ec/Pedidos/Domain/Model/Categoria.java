package pa2_u2_p7_ec.Pedidos.Domain.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;

@NamedQueries({
    @NamedQuery(name = "Categoria.buscarPorNombre", query = "SELECT c FROM Categoria c WHERE c.nombre = :nombre"),
    @NamedQuery(name = "Categoria.buscarPorDescripcion", query = "SELECT c FROM Categoria c WHERE c.descripcion = :descripcion")
})

@NamedNativeQueries({
    @NamedNativeQuery(name = "Categoria.buscarPorNombreNamedNative",query = "SELECT * FROM categorias c WHERE c.catg_nombre = :nombre",resultClass = Categoria.class),
    @NamedNativeQuery(name = "Categoria.buscarPorDescripcionNamedNative",query = "SELECT * FROM categorias c WHERE c.catg_descripcion = :descripcion",resultClass = Categoria.class)
})

@Entity
@Table(name = "categorias")
public class Categoria {

    @Id
    @SequenceGenerator(name = "categoria_seq", sequenceName = "categoria_seq_db", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "categoria_seq")
    @Column(name = "catg_id")
    private Integer id;

    @Column(name = "catg_nombre")
    private String nombre;

    @Column(name = "catg_descripcion")
    private String descripcion;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public String toString() {
        return "Categoria [id=" + id + ", nombre=" + nombre + ", descripcion=" + descripcion + "]";
    }
}
