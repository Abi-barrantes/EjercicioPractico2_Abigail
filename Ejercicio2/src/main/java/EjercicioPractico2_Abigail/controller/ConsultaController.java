/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EjercicioPractico2_Abigail.controller;

import EjercicioPractico2_Abigail.service.EventoService;
import EjercicioPractico2_Abigail.service.RolService;
import EjercicioPractico2_Abigail.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/consultas")
@RequiredArgsConstructor
public class ConsultaController {

    private final EventoService eventoService;
    private final RolService rolService;
    private final UsuarioService usuarioService;

    @GetMapping
    public String paginaConsultas(Model model) {
        model.addAttribute("roles", rolService.listarTodos());
        model.addAttribute("totalActivos", eventoService.contarActivos());
        return "consultas/index";
    }

    @GetMapping("/porEstado")
    public String porEstado(@RequestParam Boolean activo, Model model) {
        model.addAttribute("resultados", eventoService.buscarPorEstado(activo));
        model.addAttribute("titulo", "Eventos " + (activo ? "activos" : "inactivos"));
        return "consultas/resultados";
    }

    @GetMapping("/porFechas")
    public String porFechas(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin,
            Model model) {
        model.addAttribute("resultados", eventoService.buscarPorRangoDeFechas(inicio, fin));
        model.addAttribute("titulo", "Eventos entre " + inicio + " y " + fin);
        return "consultas/resultados";
    }

    @GetMapping("/porNombre")
    public String porNombre(@RequestParam String texto, Model model) {
        model.addAttribute("resultados", eventoService.buscarPorNombre(texto));
        model.addAttribute("titulo", "Eventos con: \"" + texto + "\"");
        return "consultas/resultados";
    }

    @GetMapping("/usuariosPorRol")
    public String usuariosPorRol(@RequestParam Long rolId, Model model) {
        rolService.buscarPorId(rolId).ifPresent(r -> {
            model.addAttribute("usuariosRol", usuarioService.buscarPorRol(r));
            model.addAttribute("titulo", "Usuarios con rol: " + r.getNombre());
        });
        return "consultas/usuarios";
    }
}
