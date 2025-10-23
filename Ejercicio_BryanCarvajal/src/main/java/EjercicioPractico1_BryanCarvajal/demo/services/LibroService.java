/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EjercicioPractico1_BryanCarvajal.demo.services;

import EjercicioPractico1_BryanCarvajal.demo.domain.Libro;
import EjercicioPractico1_BryanCarvajal.demo.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 *
 * @author bryan
 */

@Service
@Transactional
public class LibroService {
    
    @Autowired
    private LibroRepository libroRepositorio;
    
    public List<Libro> obtenerTodosLosLibros() {
        return libroRepositorio.findAll();
    }
    
    public Optional<Libro> obtenerLibroPorId(Long id) {
        return libroRepositorio.findById(id);
    }
    
    public Libro guardarLibro(Libro libro) {
        return libroRepositorio.save(libro);
    }
    
    public void eliminarLibro(Long id) {
        libroRepositorio.deleteById(id);
    }
    
    public List<Libro> buscarLibrosPorTitulo(String titulo) {
        return libroRepositorio.findByTituloContainingIgnoreCase(titulo);
    }
    
    public List<Libro> buscarLibrosPorAutor(String autor) {
        return libroRepositorio.findByAutorContainingIgnoreCase(autor);
    }
    
    public List<Libro> buscarLibrosPorCategoria(String nombreCategoria) {
        return libroRepositorio.findByCategoriaNombre(nombreCategoria);
    }
    
    public List<Libro> obtenerLibrosDisponibles() {
        return libroRepositorio.findLibrosDisponibles();
    }
    
    public List<Libro> obtenerLibrosPrestados() {
        return libroRepositorio.findByDisponibleFalse();
    }
    
    public Libro obtenerUltimoLibroAgregado() {
        return libroRepositorio.findTopByOrderByCreatedAtDesc();
    }
    
    public boolean existeLibroPorId(Long id) {
        return libroRepositorio.existsById(id);
    }
    
    public long contarTotalLibros() {
        return libroRepositorio.count();
    }

    public long contarLibrosDisponibles() {
        return libroRepositorio.findLibrosDisponibles().size();
    }
    
    public int contarCategorias() {
        return (int) libroRepositorio.count();
    }
}
