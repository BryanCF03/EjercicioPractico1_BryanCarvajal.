/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EjercicioPractico1_BryanCarvajal.demo.repository;

import EjercicioPractico1_BryanCarvajal.demo.domain.Queja;
import EjercicioPractico1_BryanCarvajal.demo.domain.TipoQueja;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 *
 * @author bryan
 */

@Repository
public interface QuejaRepository extends JpaRepository<Queja, Long> {
    List<Queja> findByTipo(TipoQueja tipo);
    List<Queja> findByTratado(Boolean tratado);
}