package apidefifa.apidefifa.interfaces;

import java.time.LocalDateTime;
import java.util.List;

import apidefifa.apidefifa.entidades.CambioMoneda;

public interface ICambioMonedaServicio {

    public List<CambioMoneda> listar();

    public CambioMoneda buscarPorId(long id);

    public CambioMoneda guardar(CambioMoneda cambioMoneda);

    public void eliminar(long id);

    // Método especial: filtra por rango de fechas y sigla de moneda (ej: "COP")
    public List<CambioMoneda> listarPorPeriodoYSigla(LocalDateTime desde, LocalDateTime hasta, String sigla);
}
