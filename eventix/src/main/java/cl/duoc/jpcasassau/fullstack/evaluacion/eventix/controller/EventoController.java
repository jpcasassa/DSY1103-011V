package cl.duoc.jpcasassau.fullstack.evaluacion.eventix.controller;

import cl.duoc.jpcasassau.fullstack.evaluacion.eventix.model.Evento;
import cl.duoc.jpcasassau.fullstack.evaluacion.eventix.service.EventoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/eventos")
public class EventoController {

    @Autowired
    private EventoService service;

    @PostMapping
    public ResponseEntity<String> crearEvento(@Valid @RequestBody Evento evento) {

        if (service.existeEvento(evento.getId())) {
            return ResponseEntity.badRequest()
                    .body("Ya existe un evento con ese ID");
        }

        service.guardarEvento(evento);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Evento creado correctamente");
    }

    @GetMapping
    public ResponseEntity<Map<Long, Evento>> listarEventos() {
        return ResponseEntity.ok(service.listarEventos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Evento> buscarEvento(@PathVariable Long id) {
        Evento evento = service.buscarPorId(id);

        if (evento == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(evento);
    }

    @GetMapping("/tipo/{tipo}")
    public ResponseEntity<Map<Long, Evento>> buscarPorTipo(@PathVariable String tipo) {
        Map<Long, Evento> eventos = service.buscarPorTipo(tipo);
        return ResponseEntity.ok(eventos);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarEvento(@PathVariable Long id) {
        Evento evento = service.buscarPorId(id);

        if (evento == null) {
            return ResponseEntity.notFound().build();
        }

        service.eliminarEvento(id);
        return ResponseEntity.ok("Evento eliminado correctamente");
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> actualizarEvento(@PathVariable Long id,
                                                   @Valid @RequestBody Evento evento) {

        Evento existente = service.buscarPorId(id);

        if (existente == null) {
            return ResponseEntity.notFound().build();
        }

        evento.setId(id);
        service.guardarEvento(evento);

        return ResponseEntity.ok("Evento actualizado correctamente");
    }
}