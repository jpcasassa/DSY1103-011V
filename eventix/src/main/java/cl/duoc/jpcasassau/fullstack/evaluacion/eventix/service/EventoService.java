package cl.duoc.jpcasassau.fullstack.evaluacion.eventix.service;

import cl.duoc.jpcasassau.fullstack.evaluacion.eventix.model.Evento;
import cl.duoc.jpcasassau.fullstack.evaluacion.eventix.repository.EventoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class EventoService {

    @Autowired
    private EventoRepository repository;

    public void guardarEvento(Evento evento) {
        repository.save(evento);
    }

    public Map<Long, Evento> listarEventos() {
        return repository.findAll();
    }

    public Evento buscarPorId(Long id) {
        return repository.findById(id);
    }

    public boolean existeEvento(Long id) {
        return repository.existsById(id);
    }

    public Map<Long, Evento> buscarPorTipo(String tipo) {
        return repository.findByTipo(tipo);
    }

    public void eliminarEvento(Long id) {
        repository.delete(id);
    }
}