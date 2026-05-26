package apidefifa.apidefifa.interfaces;

import java.util.List;

import apidefifa.apidefifa.entidades.Moneda;

public interface IMonedaServicio {

    // Listar todas las monedas
    public List<Moneda> listar();

    // Buscar una moneda por su ID
    public Moneda buscarPorId(long id);

    // Crear o actualizar una moneda
    public Moneda guardar(Moneda moneda);

    // Eliminar una moneda por su ID
    public void eliminar(long id);
}
