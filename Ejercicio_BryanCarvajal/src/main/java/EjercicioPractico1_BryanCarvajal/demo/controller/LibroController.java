/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EjercicioPractico1_BryanCarvajal.demo.controller;

import EjercicioPractico1_BryanCarvajal.demo.domain.Libro;
import EjercicioPractico1_BryanCarvajal.demo.domain.Categoria;
import EjercicioPractico1_BryanCarvajal.demo.services.LibroService;
import EjercicioPractico1_BryanCarvajal.demo.services.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import org.springframework.validation.BindingResult;

/**
 *
 * @author bryan
 */

@Controller
@RequestMapping("/libros")
public class LibroController {
    
    @Autowired
    private LibroService servicioLibro;
    
    @Autowired
    private CategoriaService servicioCategoria;
    
    @GetMapping
    public String listarTodosLosLibros(Model model) {
        List<Libro> libros = servicioLibro.obtenerTodosLosLibros();
        model.addAttribute("libros", libros);
        model.addAttribute("tituloPagina", "Catálogo de Libros");
        
        // Agregar estadísticas para la vista
        agregarEstadisticasAlModelo(model);
        return "libros/lista";
    }
    
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevoLibro(Model model) {
        List<Categoria> categorias = servicioCategoria.obtenerTodasLasCategorias();
        model.addAttribute("libro", new Libro());
        model.addAttribute("categorias", categorias);
        model.addAttribute("tituloPagina", "Agregar Nuevo Libro");
        return "libros/formulario";
    }
    
    @PostMapping("/guardar")
    public String guardarLibro(@Valid @ModelAttribute Libro libro, 
                              BindingResult result,
                              Model model,
                              RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            List<Categoria> categorias = servicioCategoria.obtenerTodasLasCategorias();
            model.addAttribute("categorias", categorias);
            model.addAttribute("tituloPagina", 
                libro.getId() != null ? "Editar Libro" : "Agregar Nuevo Libro");
            return "libros/formulario";
        }

        servicioLibro.guardarLibro(libro);
        redirectAttributes.addFlashAttribute("mensaje", 
            libro.getId() != null ? "Libro actualizado exitosamente" : "Libro guardado exitosamente");
        redirectAttributes.addFlashAttribute("tipoMensaje", "success");
        return "redirect:/libros";
    }
    
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditarLibro(@PathVariable Long id, Model model) {
        Libro libro = servicioLibro.obtenerLibroPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("ID de libro inválido: " + id));
        List<Categoria> categorias = servicioCategoria.obtenerTodasLasCategorias();
        
        model.addAttribute("libro", libro);
        model.addAttribute("categorias", categorias);
        model.addAttribute("tituloPagina", "Editar Libro");
        return "libros/formulario";
    }
    
    @GetMapping("/eliminar/{id}")
    public String eliminarLibro(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            servicioLibro.eliminarLibro(id);
            redirectAttributes.addFlashAttribute("mensaje", "Libro eliminado exitosamente");
            redirectAttributes.addFlashAttribute("tipoMensaje", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al eliminar el libro: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipoMensaje", "danger");
        }
        return "redirect:/libros";
    }
    
    @GetMapping("/buscar")
    public String buscarLibros(@RequestParam String query, Model model) {
        List<Libro> librosPorTitulo = servicioLibro.buscarLibrosPorTitulo(query);
        List<Libro> librosPorAutor = servicioLibro.buscarLibrosPorAutor(query);
        
        // Combinar resultados evitando duplicados
        librosPorTitulo.addAll(librosPorAutor.stream()
                .filter(libro -> !librosPorTitulo.contains(libro))
                .toList());
        
        model.addAttribute("libros", librosPorTitulo);
        model.addAttribute("query", query); // Cambiado de "consulta" a "query" para coincidir con la vista
        model.addAttribute("tituloPagina", "Resultados de búsqueda: " + query);
        
        // Agregar estadísticas para la vista de búsqueda
        agregarEstadisticasAlModelo(model);
        return "libros/lista";
    }
    
    @GetMapping("/disponibles")
    public String listarLibrosDisponibles(Model model) {
        List<Libro> libros = servicioLibro.obtenerLibrosDisponibles();
        model.addAttribute("libros", libros);
        model.addAttribute("tituloPagina", "Libros Disponibles");
        
        // Agregar estadísticas para la vista
        agregarEstadisticasAlModelo(model);
        return "libros/lista";
    }
    
    @GetMapping("/prestados")
    public String listarLibrosPrestados(Model model) {
        List<Libro> libros = servicioLibro.obtenerLibrosPrestados();
        model.addAttribute("libros", libros);
        model.addAttribute("tituloPagina", "Libros Prestados");
        
        // Agregar estadísticas para la vista
        agregarEstadisticasAlModelo(model);
        return "libros/lista";
    }
    
    /**
     * Método auxiliar para agregar estadísticas al modelo
     */
    private void agregarEstadisticasAlModelo(Model model) {
        List<Libro> todosLosLibros = servicioLibro.obtenerTodosLosLibros();
        List<Libro> librosDisponibles = servicioLibro.obtenerLibrosDisponibles();
        List<Categoria> categorias = servicioCategoria.obtenerTodasLasCategorias();
        
        model.addAttribute("librosDisponibles", librosDisponibles.size());
        model.addAttribute("totalCategorias", categorias.size());
        
        // Si no tienes servicio de usuarios, puedes poner un valor por defecto o calcularlo
        // Por ahora pondré un valor calculado basado en préstamos
        int usuariosActivos = calcularUsuariosActivos();
        model.addAttribute("usuariosActivos", usuariosActivos);
    }
    
    /**
     * Método para calcular usuarios activos (puedes implementar tu lógica aquí)
     * Por ahora es un ejemplo básico
     */
    private int calcularUsuariosActivos() {
        // Esta es una implementación de ejemplo
        // Deberías reemplazarla con tu lógica real de usuarios
        List<Libro> librosPrestados = servicioLibro.obtenerLibrosPrestados();
        
        // Simulamos que cada libro prestado representa un usuario activo
        // En una implementación real, deberías tener un servicio de usuarios
        return Math.min(librosPrestados.size(), 10); // Máximo 10 para el ejemplo
    }
    
    // Método adicional para manejar errores
    @ExceptionHandler(IllegalArgumentException.class)
    public String manejarError(IllegalArgumentException e, RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("mensaje", e.getMessage());
        redirectAttributes.addFlashAttribute("tipoMensaje", "danger");
        return "redirect:/libros";
    }
}