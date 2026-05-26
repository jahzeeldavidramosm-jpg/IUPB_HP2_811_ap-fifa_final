package apidefifa.apidefifa.controladores;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import apidefifa.apidefifa.entidades.CambioMoneda;
import apidefifa.apidefifa.interfaces.ICambioMonedaServicio;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/api/cambios")
public class CambioMonedaControlador {

    private ICambioMonedaServicio servicio;

    public CambioMonedaControlador(ICambioMonedaServicio servicio) {
        this.servicio = servicio;
    }

    // GET http://localhost:8080/api/cambios/listar
    @GetMapping("/listar")
    public List<CambioMoneda> listar() {
        return servicio.listar();
    }

    // GET http://localhost:8080/api/cambios/buscar/1
    @GetMapping("/buscar/{id}")
    public ResponseEntity<CambioMoneda> buscarPorId(@PathVariable long id) {
        CambioMoneda cambio = servicio.buscarPorId(id);
        if (cambio != null) {
            return ResponseEntity.ok(cambio);
        }
        return ResponseEntity.notFound().build();
    }

    // POST http://localhost:8080/api/cambios/agregar
    // Body JSON: { "moneda": { "id": 1 }, "fecha": "2024-01-15T10:30:00", "valor": 4100.50 }
    @PostMapping("/agregar")
    public CambioMoneda agregar(@RequestBody CambioMoneda cambioMoneda) {
        return servicio.guardar(cambioMoneda);
    }

    // PUT http://localhost:8080/api/cambios/actualizar/1
    @PutMapping("/actualizar/{id}")
    public ResponseEntity<CambioMoneda> actualizar(@PathVariable long id, @RequestBody CambioMoneda cambioMoneda) {
        CambioMoneda existente = servicio.buscarPorId(id);
        if (existente != null) {
            cambioMoneda.setId(id);
            return ResponseEntity.ok(servicio.guardar(cambioMoneda));
        }
        return ResponseEntity.notFound().build();
    }

    // DELETE http://localhost:8080/api/cambios/eliminar/1
    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<String> eliminar(@PathVariable long id) {
        CambioMoneda existente = servicio.buscarPorId(id);
        if (existente != null) {
            servicio.eliminar(id);
            return ResponseEntity.ok("Cambio eliminado correctamente");
        }
        return ResponseEntity.notFound().build();
    }

    // -------------------------------------------------------
    // MÉTODO ESPECIAL: filtrar cambios por periodo y sigla
    // GET http://localhost:8080/api/cambios/listarporperiodo
    // Body JSON:
    // {
    //   "desde": "2024-01-01T00:00:00",
    //   "hasta": "2024-06-01T00:00:00",
    //   "sigla": "COP"
    // }
    // -------------------------------------------------------
    @GetMapping("/listarporperiodo")
    public List<CambioMoneda> listarPorPeriodo(@RequestBody Map<String, String> filtro) {
        LocalDateTime desde = LocalDateTime.parse(filtro.get("desde"));
        LocalDateTime hasta = LocalDateTime.parse(filtro.get("hasta"));
        String sigla = filtro.get("sigla");
        return servicio.listarPorPeriodoYSigla(desde, hasta, sigla);
    }
}
