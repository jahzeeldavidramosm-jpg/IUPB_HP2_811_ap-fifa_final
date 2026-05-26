package apidefifa.apidefifa.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import apidefifa.apidefifa.entidades.Moneda;

@Repository
public interface MonedaRepositorio extends JpaRepository<Moneda, Long> {

    // Spring genera automáticamente la consulta por el nombre del método
    // Útil para buscar por sigla (ej: "COP", "USD")
    Moneda findBySigla(String sigla);
}
