/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EjercicioPractico2_Abigail.service;

import EjercicioPractico2_Abigail.domain.Evento;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface EventoService {
    List<Evento> listarTodos();
    Optional<Evento> buscarPorId(Long id);
    void guardar(Evento evento);
    void eliminar(Long id);
    List<Evento> buscarPorEstado(Boolean activo);
    List<Evento> buscarPorRangoDeFechas(LocalDate inicio, LocalDate fin);
    List<Evento> buscarPorNombre(String texto);
    long contarActivos();
}
