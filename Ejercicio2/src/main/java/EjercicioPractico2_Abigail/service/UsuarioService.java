/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EjercicioPractico2_Abigail.service;

import EjercicioPractico2_Abigail.domain.Rol;
import EjercicioPractico2_Abigail.domain.Usuario;
import java.util.List;
import java.util.Optional;

public interface UsuarioService {
    List<Usuario> listarTodos();
    Optional<Usuario> buscarPorId(Long id);
    void guardar(Usuario usuario);
    void eliminar(Long id);
    List<Usuario> buscarPorRol(Rol rol);
}
