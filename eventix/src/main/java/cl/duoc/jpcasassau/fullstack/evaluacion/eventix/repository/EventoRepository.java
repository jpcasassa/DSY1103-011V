package cl.duoc.jpcasassau.fullstack.evaluacion.eventix.repository;

import cl.duoc.jpcasassau.fullstack.evaluacion.eventix.model.Evento;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
public class EventoRepository {

    private Map<Long, Evento> eventos = new HashMap<>();

    public void save(Evento evento) {
        eventos.put(evento.getId(), evento);
    }

    public Map<Long, Evento> findAll(){
        return eventos;
    }

    public Evento findById(Long id) {
        return eventos.get(id);
    }

    public boolean existsById(Long id) {
        return eventos.containsKey(id);
    }

    public Map<Long, Evento> findByTipo(String tipo) {
        Map<Long, Evento> filtrados = new HashMap<>();

        for (Map.Entry<Long, Evento> entry : eventos.entrySet()) {
            if (entry.getValue().getTipo().equalsIgnoreCase(tipo)) {
                filtrados.put(entry.getKey(), entry.getValue());
            }
        }

        return filtrados;
    }

    public void delete(Long id) {
        eventos.remove(id);
    }
}