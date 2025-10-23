/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EjercicioPractico1_BryanCarvajal.demo.services;

import EjercicioPractico1_BryanCarvajal.demo.domain.Queja;
import EjercicioPractico1_BryanCarvajal.demo.domain.TipoQueja;
import EjercicioPractico1_BryanCarvajal.demo.repository.QuejaRepository;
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
public class QuejaService {
    
    @Autowired
    private QuejaRepository quejaRepositorio;
    
    public Queja guardarQueja(Queja queja) {
        return quejaRepositorio.save(queja);
    }
    
    public List<Queja> obtenerTodasLasQuejas() {
        return quejaRepositorio.findAll();
    }
    
    public List<Queja> obtenerQuejasPorTipo(TipoQueja tipo) {
        return quejaRepositorio.findByTipo(tipo);
    }
    
    public List<Queja> obtenerQuejasNoTratadas() {
        return quejaRepositorio.findByTratado(false);
    }
    
    public List<Queja> obtenerQuejasTratadas() {
        return quejaRepositorio.findByTratado(true);
    }
    
    public Optional<Queja> obtenerQuejaPorId(Long id) {
        return quejaRepositorio.findById(id);
    }
    
    public void marcarComoTratada(Long id) {
        Optional<Queja> quejaOpt = quejaRepositorio.findById(id);
        if (quejaOpt.isPresent()) {
            Queja queja = quejaOpt.get();
            queja.setTratado(true);
            quejaRepositorio.save(queja);
        }
    }
    
    public long contarQuejasNoTratadas() {
        return quejaRepositorio.findByTratado(false).size();
    }
    
    public long contarQuejasPorTipo(TipoQueja tipo) {
        return quejaRepositorio.findByTipo(tipo).size();
    }
}
