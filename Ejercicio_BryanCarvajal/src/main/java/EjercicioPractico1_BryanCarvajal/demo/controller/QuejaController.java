/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EjercicioPractico1_BryanCarvajal.demo.controller;

import EjercicioPractico1_BryanCarvajal.demo.domain.Queja;
import EjercicioPractico1_BryanCarvajal.demo.domain.TipoQueja;
import EjercicioPractico1_BryanCarvajal.demo.services.QuejaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 *
 * @author bryan
 */

@Controller
@RequestMapping("/quejas")
public class QuejaController {
    
    @Autowired
    private QuejaService servicioQueja;
    
    @GetMapping
    public String mostrarFormularioQueja(Model model) {
        model.addAttribute("queja", new Queja());
        model.addAttribute("tiposQueja", TipoQueja.values());
        model.addAttribute("tituloPagina", "Quejas y Sugerencias");
        return "quejas/formulario";
    }
    
    @PostMapping("/enviar")
    public String enviarQueja(@ModelAttribute Queja queja, RedirectAttributes redirectAttributes) {
        servicioQueja.guardarQueja(queja);
        redirectAttributes.addFlashAttribute("mensaje", 
            "¡Gracias! Tu " + queja.getTipo().toString().toLowerCase() + " ha sido enviada correctamente.");
        return "redirect:/quejas";
    }
    
    @GetMapping("/admin")
    public String administrarQuejas(Model model) {
        model.addAttribute("quejas", servicioQueja.obtenerTodasLasQuejas());
        model.addAttribute("quejasNoTratadas", servicioQueja.obtenerQuejasNoTratadas());
        model.addAttribute("tituloPagina", "Administrar Quejas y Sugerencias");
        return "quejas/administrar";
    }
    
    @GetMapping("/marcar-tratada/{id}")
    public String marcarQuejaComoTratada(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        servicioQueja.marcarComoTratada(id);
        redirectAttributes.addFlashAttribute("mensaje", "Queja marcada como tratada");
        return "redirect:/quejas/admin";
    }
}
