package apidefifa.apidefifa.interfaces;

import java.util.List;

import apidefifa.apidefifa.entidades.Pais;

public interface IPaisServicio {

    public List<Pais> listar();

    public Pais buscarPorId(long id);

    public Pais guardar(Pais pais);

    public void eliminar(long id);
}
