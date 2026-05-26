package apidefifa.apidefifa.entidades;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "pais")
public class Pais {

    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "pais", length = 50)
    private String nombre;

    @Column(name = "codigoalfa2", length = 5)
    private String codigoAlfa2;

    @Column(name = "codigoalfa3", length = 5)
    private String codigoAlfa3;

    @ManyToOne
    @JoinColumn(name = "idmoneda", referencedColumnName = "id")
    private Moneda moneda;

    @Column(name = "mapa")
    private byte[] mapa;

    @Column(name = "bandera")
    private byte[] bandera;

    public Pais() {}

    public Pais(long id, String nombre, String codigoAlfa2, String codigoAlfa3, Moneda moneda) {
        this.id = id;
        this.nombre = nombre;
        this.codigoAlfa2 = codigoAlfa2;
        this.codigoAlfa3 = codigoAlfa3;
        this.moneda = moneda;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getCodigoAlfa2() { return codigoAlfa2; }
    public void setCodigoAlfa2(String codigoAlfa2) { this.codigoAlfa2 = codigoAlfa2; }
    public String getCodigoAlfa3() { return codigoAlfa3; }
    public void setCodigoAlfa3(String codigoAlfa3) { this.codigoAlfa3 = codigoAlfa3; }
    public Moneda getMoneda() { return moneda; }
    public void setMoneda(Moneda moneda) { this.moneda = moneda; }
    public byte[] getMapa() { return mapa; }
    public void setMapa(byte[] mapa) { this.mapa = mapa; }
    public byte[] getBandera() { return bandera; }
    public void setBandera(byte[] bandera) { this.bandera = bandera; }
}
