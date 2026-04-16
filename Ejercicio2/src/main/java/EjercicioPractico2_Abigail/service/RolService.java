/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EjercicioPractico2_Abigail.service;

import  EjercicioPractico2_Abigail.domain.Rol;
import java.util.List;
import java.util.Optional;

public interface RolService {
    List<Rol> listarTodos();
    Optional<Rol> buscarPorId(Long id);
    void guardar(Rol rol);
    void eliminar(Long id);
}
