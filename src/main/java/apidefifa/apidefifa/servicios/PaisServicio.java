package apidefifa.apidefifa.servicios;

import java.util.List;

import org.springframework.stereotype.Service;

import apidefifa.apidefifa.entidades.Pais;
import apidefifa.apidefifa.interfaces.IPaisServicio;
import apidefifa.apidefifa.repositorios.PaisRepositorio;

@Service
public class PaisServicio implements IPaisServicio {

    private PaisRepositorio repositorio;

    public PaisServicio(PaisRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public List<Pais> listar() {
        return repositorio.findAll();
    }

    @Override
    public Pais buscarPorId(long id) {
        var resultado = repositorio.findById(id);
        if (resultado.isPresent()) {
            return resultado.get();
        }
        return null;
    }

    @Override
    public Pais guardar(Pais pais) {
        return repositorio.save(pais);
    }

    @Override
    public void eliminar(long id) {
        repositorio.deleteById(id);
    }
}
