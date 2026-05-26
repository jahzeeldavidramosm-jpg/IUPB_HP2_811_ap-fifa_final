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

import apidefifa.apidefifa.entidades.Moneda;
import apidefifa.apidefifa.interfaces.IMonedaServicio;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/api/monedas")
public class MonedaControlador {

    private IMonedaServicio servicio;

    public MonedaControlador(IMonedaServicio servicio) {
        this.servicio = servicio;
    }

    // GET http://localhost:8080/api/monedas/listar
    @GetMapping("/listar")
    public List<Moneda> listar() {
        return servicio.listar();
    }

    // GET http://localhost:8080/api/monedas/buscar/1
    @GetMapping("/buscar/{id}")
    public ResponseEntity<Moneda> buscarPorId(@PathVariable long id) {
        Moneda moneda = servicio.buscarPorId(id);
        if (moneda != null) {
            return ResponseEntity.ok(moneda);
        }
        return ResponseEntity.notFound().build();
    }

    // POST http://localhost:8080/api/monedas/agregar
    // Body JSON: { "nombre": "Peso colombiano", "sigla": "COP", "simbolo": "$", "emisor": "Banco de la República" }
    @PostMapping("/agregar")
    public Moneda agregar(@RequestBody Moneda moneda) {
        return servicio.guardar(moneda);
    }

    // PUT http://localhost:8080/api/monedas/actualizar/1
    // Body JSON con los campos a modificar
    @PutMapping("/actualizar/{id}")
    public ResponseEntity<Moneda> actualizar(@PathVariable long id, @RequestBody Moneda moneda) {
        Moneda existente = servicio.buscarPorId(id);
        if (existente != null) {
            moneda.setId(id);
            return ResponseEntity.ok(servicio.guardar(moneda));
        }
        return ResponseEntity.notFound().build();
    }

    // DELETE http://localhost:8080/api/monedas/eliminar/1
    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<String> eliminar(@PathVariable long id) {
        Moneda existente = servicio.buscarPorId(id);
        if (existente != null) {
            servicio.eliminar(id);
            return ResponseEntity.ok("Moneda eliminada correctamente");
        }
        return ResponseEntity.notFound().build();
    }
}
