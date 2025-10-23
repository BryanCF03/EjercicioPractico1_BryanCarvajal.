/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EjercicioPractico1_BryanCarvajal.demo.repository;

import EjercicioPractico1_BryanCarvajal.demo.domain.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;



/**
 *
 * @author bryan
 */

@Repository
public interface LibroRepository extends JpaRepository<Libro, Long> {
    
    List<Libro> findByTituloContainingIgnoreCase(String titulo);
    
    List<Libro> findByAutorContainingIgnoreCase(String autor);
    
    List<Libro> findByCategoriaNombre(String nombreCategoria);
    
    @Query("SELECT l FROM Libro l WHERE l.disponible = true ORDER BY l.createdAt DESC")
    List<Libro> findLibrosDisponibles();
    
    @Query("SELECT l FROM Libro l ORDER BY l.createdAt DESC LIMIT 1")
    Libro findTopByOrderByCreatedAtDesc();

    public List<Libro> findByDisponibleFalse();
}
