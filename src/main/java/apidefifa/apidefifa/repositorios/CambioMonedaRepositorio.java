package apidefifa.apidefifa.repositorios;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import apidefifa.apidefifa.entidades.CambioMoneda;

@Repository
public interface CambioMonedaRepositorio extends JpaRepository<CambioMoneda, Long> {

    // Consulta JPQL: filtra por rango de fechas y sigla de la moneda
    // Se usará desde el servicio para el método web especial del taller
    @Query("SELECT c FROM CambioMoneda c WHERE c.fecha BETWEEN :desde AND :hasta AND c.moneda.sigla = :sigla")
    List<CambioMoneda> listarPorPeriodoYSigla(
            @Param("desde") LocalDateTime desde,
            @Param("hasta") LocalDateTime hasta,
            @Param("sigla") String sigla);
}
