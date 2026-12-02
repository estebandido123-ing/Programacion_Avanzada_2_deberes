package pa2_u2_p7_ec.Pedidos.Domain.Model;

import java.time.LocalDateTime;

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
    @NamedQuery(name = "Factura.buscarPorNumero", query = "SELECT f FROM Factura f WHERE f.numero = :numero"),
    @NamedQuery(name = "Factura.buscarPorTotal", query = "SELECT f FROM Factura f WHERE f.total = :total")
})

@NamedNativeQueries({
    @NamedNativeQuery(name = "Factura.buscarPorNumeroNamedNative",query = "SELECT * FROM facturas f WHERE f.fact_numero = :numero",resultClass = Factura.class),
    @NamedNativeQuery(name = "Factura.buscarPorTotalNamedNative",query = "SELECT * FROM facturas f WHERE f.fact_total = :total",resultClass = Factura.class)
})

@Entity
@Table(name = "facturas")
public class Factura {

    @Id
    @SequenceGenerator(name = "factura_seq", sequenceName = "factura_seq_db", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "factura_seq")
    @Column(name = "fact_id")
    private Integer id;

    @Column(name = "fact_numero")
    private String numero;

    @Column(name = "fact_total")
    private Double total;

    @Column(name = "fact_fecha")
    private LocalDateTime fecha;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    @Override
    public String toString() {
        return "Factura [id=" + id + ", numero=" + numero + ", total=" + total + ", fecha=" + fecha + "]";
    }
}