package apidefifa.apidefifa.servicios;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import apidefifa.apidefifa.entidades.CambioMoneda;
import apidefifa.apidefifa.interfaces.ICambioMonedaServicio;
import apidefifa.apidefifa.repositorios.CambioMonedaRepositorio;

@Service
public class CambioMonedaServicio implements ICambioMonedaServicio {

    private CambioMonedaRepositorio repositorio;

    public CambioMonedaServicio(CambioMonedaRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public List<CambioMoneda> listar() {
        return repositorio.findAll();
    }

    @Override
    public CambioMoneda buscarPorId(long id) {
        var resultado = repositorio.findById(id);
        if (resultado.isPresent()) {
            return resultado.get();
        }
        return null;
    }

    @Override
    public CambioMoneda guardar(CambioMoneda cambioMoneda) {
        return repositorio.save(cambioMoneda);
    }

    @Override
    public void eliminar(long id) {
        repositorio.deleteById(id);
    }

    @Override
    public List<CambioMoneda> listarPorPeriodoYSigla(LocalDateTime desde, LocalDateTime hasta, String sigla) {
        return repositorio.listarPorPeriodoYSigla(desde, hasta, sigla);
    }
}
