package EjercicioPractico2_Abigail.service.impl;

import EjercicioPractico2_Abigail.domain.Evento;
import EjercicioPractico2_Abigail.repository.EventoRepository;
import EjercicioPractico2_Abigail.service.EventoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EventoServiceImpl implements EventoService {

    private final EventoRepository eventoRepository;

    @Override
    public List<Evento> listarTodos() {
        return eventoRepository.findAll();
    }

    @Override
    public Optional<Evento> buscarPorId(Long id) {
        return eventoRepository.findById(id);
    }

    @Override
    public void guardar(Evento evento) {
        eventoRepository.save(evento);
    }

    @Override
    public void eliminar(Long id) {
        eventoRepository.deleteById(id);
    }

    @Override
    public List<Evento> buscarPorEstado(Boolean activo) {
        return eventoRepository.findByActivo(activo);
    }

    @Override
    public List<Evento> buscarPorRangoDeFechas(LocalDate inicio, LocalDate fin) {
        return eventoRepository.findByFechaBetween(inicio, fin);
    }

    @Override
    public List<Evento> buscarPorNombre(String texto) {
        return eventoRepository.findByNombreContainingIgnoreCase(texto);
    }

    @Override
    public long contarActivos() {
        return eventoRepository.countByActivoTrue();
    }
}
