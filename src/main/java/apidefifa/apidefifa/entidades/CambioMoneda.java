package apidefifa.apidefifa.entidades;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "cambiomoneda")
public class CambioMoneda {

    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne
    @JoinColumn(name = "idmoneda", referencedColumnName = "id")
    private Moneda moneda;

    @Column(name = "fecha")
    private LocalDateTime fecha;

    @Column(name = "cambio")
    private float valor;

    public CambioMoneda() {}

    public CambioMoneda(long id, Moneda moneda, LocalDateTime fecha, float valor) {
        this.id = id;
        this.moneda = moneda;
        this.fecha = fecha;
        this.valor = valor;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public Moneda getMoneda() { return moneda; }
    public void setMoneda(Moneda moneda) { this.moneda = moneda; }
    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }
    public float getValor() { return valor; }
    public void setValor(float valor) { this.valor = valor; }
}
