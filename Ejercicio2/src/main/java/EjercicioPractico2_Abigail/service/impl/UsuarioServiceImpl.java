package EjercicioPractico2_Abigail.service.impl;

import EjercicioPractico2_Abigail.domain.Rol;
import EjercicioPractico2_Abigail.domain.Usuario;
import EjercicioPractico2_Abigail.repository.UsuarioRepository;
import EjercicioPractico2_Abigail.service.CorreoService;
import EjercicioPractico2_Abigail.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final CorreoService correoService;

    @Override
    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    @Override
    public Optional<Usuario> buscarPorId(Long id) {
        return usuarioRepository.findById(id);
    }

    @Override
    public void guardar(Usuario usuario) {
        boolean esNuevo = (usuario.getId() == null);
        if (esNuevo) {
            usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
            usuarioRepository.save(usuario);
            try {
                correoService.enviarBienvenida(usuario.getEmail(), usuario.getNombre());
            } catch (Exception e) {
                // Si falla el correo no interrumpe el flujo
            }
        } else {
            // On edit: only re-encode if password field is not empty
            if (usuario.getPassword() != null && !usuario.getPassword().isBlank()) {
                usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
            } else {
                // Keep existing password
                usuarioRepository.findById(usuario.getId())
                    .ifPresent(u -> usuario.setPassword(u.getPassword()));
            }
            usuarioRepository.save(usuario);
        }
    }

    @Override
    public void eliminar(Long id) {
        usuarioRepository.deleteById(id);
    }

    @Override
    public List<Usuario> buscarPorRol(Rol rol) {
        return usuarioRepository.findByRol(rol);
    }
}
