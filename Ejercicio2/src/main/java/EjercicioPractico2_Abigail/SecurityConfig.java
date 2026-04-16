/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EjercicioPractico2_Abigail;

import EjercicioPractico2_Abigail.domain.Usuario;
import EjercicioPractico2_Abigail.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.*;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import java.util.List;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final UsuarioRepository usuarioRepository;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

@Bean
public UserDetailsService userDetailsService() {
    return email -> {
        // 1. Buscamos el usuario en tu base de datos
        Usuario u = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + email));

        // 2. Construimos el usuario de Spring Security usando sus estados
        return org.springframework.security.core.userdetails.User.withUsername(u.getEmail())
                .password(u.getPassword())
                .disabled(!u.getActivo()) // Aquí validamos tu columna 'activo' de SQL
                .authorities("ROLE_" + u.getRol().getNombre())
                .build();
    };
}


    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http    
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/login", "/css/**", "/js/**").permitAll()
                .requestMatchers("/usuarios/**", "/roles/**").hasRole("ADMIN")
                .requestMatchers("/eventos/nuevo", "/eventos/editar/**",
                                 "/eventos/guardar", "/eventos/eliminar/**")
                    .hasAnyRole("ADMIN", "ORGANIZADOR")
                .requestMatchers("/eventos/**", "/consultas/**").authenticated()
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login")
                .successHandler((req, res, auth) -> {
                    String rol = auth.getAuthorities().iterator().next().getAuthority();
                    if (rol.equals("ROLE_ADMIN")) res.sendRedirect("/usuarios");
                    else if (rol.equals("ROLE_ORGANIZADOR")) res.sendRedirect("/eventos");
                    else res.sendRedirect("/eventos");
                })
                .permitAll()
            )
            .logout(logout -> logout.logoutSuccessUrl("/login").permitAll());
    
        return http.build();
    }
}