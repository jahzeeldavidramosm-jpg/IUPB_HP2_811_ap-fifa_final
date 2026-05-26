package apidefifa.apidefifa.servicios;

import java.util.List;

import org.springframework.stereotype.Service;

import apidefifa.apidefifa.entidades.Moneda;
import apidefifa.apidefifa.interfaces.IMonedaServicio;
import apidefifa.apidefifa.repositorios.MonedaRepositorio;

@Service
public class MonedaServicio implements IMonedaServicio {

    private MonedaRepositorio repositorio;

    // Inyección de dependencias por constructor
    public MonedaServicio(MonedaRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public List<Moneda> listar() {
        return repositorio.findAll();
    }

    @Override
    public Moneda buscarPorId(long id) {
        var resultado = repositorio.findById(id);
        if (resultado.isPresent()) {
            return resultado.get();
        }
        return null;
    }

    @Override
    public Moneda guardar(Moneda moneda) {
        return repositorio.save(moneda);
    }

    @Override
    public void eliminar(long id) {
        repositorio.deleteById(id);
    }
}
