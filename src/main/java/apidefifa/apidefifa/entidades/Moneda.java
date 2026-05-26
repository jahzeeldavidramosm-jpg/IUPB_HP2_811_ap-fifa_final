package apidefifa.apidefifa.entidades;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "moneda")
public class Moneda {

    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "moneda", length = 100)
    private String nombre;

    @Column(name = "sigla", length = 5)
    private String sigla;

    @Column(name = "simbolo", length = 5)
    private String simbolo;

    @Column(name = "emisor", length = 100)
    private String emisor;

    @Column(name = "imagen")
    private byte[] imagen;

    @JsonIgnore
    @OneToMany(mappedBy = "moneda")
    private List<CambioMoneda> cambios = new ArrayList<>();

    @JsonIgnore
    @OneToMany(mappedBy = "moneda")
    private List<Pais> paises = new ArrayList<>();

    public Moneda() {}

    public Moneda(long id, String nombre, String sigla, String simbolo, String emisor) {
        this.id = id;
        this.nombre = nombre;
        this.sigla = sigla;
        this.simbolo = simbolo;
        this.emisor = emisor;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getSigla() { return sigla; }
    public void setSigla(String sigla) { this.sigla = sigla; }
    public String getSimbolo() { return simbolo; }
    public void setSimbolo(String simbolo) { this.simbolo = simbolo; }
    public String getEmisor() { return emisor; }
    public void setEmisor(String emisor) { this.emisor = emisor; }
    public byte[] getImagen() { return imagen; }
    public void setImagen(byte[] imagen) { this.imagen = imagen; }
    public List<CambioMoneda> getCambios() { return cambios; }
    public void setCambios(List<CambioMoneda> cambios) { this.cambios = cambios; }
    public List<Pais> getPaises() { return paises; }
    public void setPaises(List<Pais> paises) { this.paises = paises; }
}
