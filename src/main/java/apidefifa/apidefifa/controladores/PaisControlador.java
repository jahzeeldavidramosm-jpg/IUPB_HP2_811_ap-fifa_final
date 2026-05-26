package apidefifa.apidefifa.controladores;

import java.util.List;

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

import apidefifa.apidefifa.entidades.Pais;
import apidefifa.apidefifa.interfaces.IPaisServicio;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/api/paises")
public class PaisControlador {

    private IPaisServicio servicio;

    public PaisControlador(IPaisServicio servicio) {
        this.servicio = servicio;
    }

    // GET http://localhost:8080/api/paises/listar
    @GetMapping("/listar")
    public List<Pais> listar() {
        return servicio.listar();
    }

    // GET http://localhost:8080/api/paises/buscar/1
    @GetMapping("/buscar/{id}")
    public ResponseEntity<Pais> buscarPorId(@PathVariable long id) {
        Pais pais = servicio.buscarPorId(id);
        if (pais != null) {
            return ResponseEntity.ok(pais);
        }
        return ResponseEntity.notFound().build();
    }

    // POST http://localhost:8080/api/paises/agregar
    // Body JSON: { "nombre": "Colombia", "codigoAlfa2": "CO", "codigoAlfa3": "COL", "moneda": { "id": 1 } }
    @PostMapping("/agregar")
    public Pais agregar(@RequestBody Pais pais) {
        return servicio.guardar(pais);
    }

    // PUT http://localhost:8080/api/paises/actualizar/1
    @PutMapping("/actualizar/{id}")
    public ResponseEntity<Pais> actualizar(@PathVariable long id, @RequestBody Pais pais) {
        Pais existente = servicio.buscarPorId(id);
        if (existente != null) {
            pais.setId(id);
            return ResponseEntity.ok(servicio.guardar(pais));
        }
        return ResponseEntity.notFound().build();
    }

    // DELETE http://localhost:8080/api/paises/eliminar/1
    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<String> eliminar(@PathVariable long id) {
        Pais existente = servicio.buscarPorId(id);
        if (existente != null) {
            servicio.eliminar(id);
            return ResponseEntity.ok("País eliminado correctamente");
        }
        return ResponseEntity.notFound().build();
    }
}
