/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EjercicioPractico1_BryanCarvajal.demo.controller;
import EjercicioPractico1_BryanCarvajal.demo.domain.Libro;
import EjercicioPractico1_BryanCarvajal.demo.services.CategoriaService;
import EjercicioPractico1_BryanCarvajal.demo.services.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 *
 * @author bryan
 */
@Controller
public class HomeControler {
    @Autowired
    private LibroService servicioLibro;
    
    @Autowired
    private CategoriaService servicioCategoria;
    
    @GetMapping("/")
    public String mostrarPaginaInicio(Model model) {
        Libro ultimoLibro = servicioLibro.obtenerUltimoLibroAgregado();
        long totalLibros = servicioLibro.contarTotalLibros();
        long librosDisponibles = servicioLibro.contarLibrosDisponibles();
        long totalCategorias = servicioCategoria.obtenerTodasLasCategorias().size();
        
        model.addAttribute("ultimoLibro", ultimoLibro);
        model.addAttribute("totalLibros", totalLibros);
        model.addAttribute("librosDisponibles", librosDisponibles);
        model.addAttribute("totalCategorias", totalCategorias);
        model.addAttribute("tituloPagina", "Biblioteca Municipal - Inicio");
        
        return "index";
    }
    
    @GetMapping("/acerca")
    public String mostrarAcercaDe(Model model) {
        model.addAttribute("tituloPagina", "Acerca de Nosotros");
        return "acerca";
    }

}
