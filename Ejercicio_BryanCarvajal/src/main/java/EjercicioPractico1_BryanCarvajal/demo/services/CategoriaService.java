/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EjercicioPractico1_BryanCarvajal.demo.services;

import EjercicioPractico1_BryanCarvajal.demo.domain.Categoria;
import EjercicioPractico1_BryanCarvajal.demo.repository.CategoriaRepository;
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
public class CategoriaService {
    
    @Autowired
    private CategoriaRepository categoriaRepositorio;
    
    public List<Categoria> obtenerTodasLasCategorias() {
        return categoriaRepositorio.findAll();
    }
    
    public Optional<Categoria> obtenerCategoriaPorId(Long id) {
        return categoriaRepositorio.findById(id);
    }
    
    public Categoria guardarCategoria(Categoria categoria) {
        return categoriaRepositorio.save(categoria);
    }
    
    public void eliminarCategoria(Long id) {
        categoriaRepositorio.deleteById(id);
    }
    
    public Categoria obtenerCategoriaPorNombre(String nombre) {
        return categoriaRepositorio.findByNombre(nombre);
    }
    
    public boolean existeCategoriaPorId(Long id) {
        return categoriaRepositorio.existsById(id);
    }
}
