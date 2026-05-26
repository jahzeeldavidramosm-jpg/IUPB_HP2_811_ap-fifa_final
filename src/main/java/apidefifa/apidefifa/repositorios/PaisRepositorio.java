package apidefifa.apidefifa.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import apidefifa.apidefifa.entidades.Pais;

@Repository
public interface PaisRepositorio extends JpaRepository<Pais, Long> {

    // Búsqueda por código alfa2 o alfa3 (ej: "CO" o "COL")
    Pais findByCodigoAlfa2(String codigoAlfa2);

    Pais findByCodigoAlfa3(String codigoAlfa3);
}
