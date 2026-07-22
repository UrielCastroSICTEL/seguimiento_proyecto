/**
 * 
 */
package com.sictel.gestion.proyecto.business.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.sictel.gestion.proyecto.business.entitie.ProyectoHisto;

/**
 * @author Uriel Castro ucastro@sictel.com
 *
 */
public interface ProyectoHistoRepository extends JpaRepository<ProyectoHisto, Long> {

	@Query("SELECT p FROM ProyectoHisto p WHERE p.proyectoId = ?1 ORDER BY p.proyectoHistoId DESC LIMIT 1")
	ProyectoHisto contratoUltimo(UUID proyectoId);

	@Query("SELECT p FROM ProyectoHisto p WHERE p.proyectoId = ?1")
	List<ProyectoHisto> histo(UUID proyectoId);

	@Query("SELECT MAX(p.proyectoHistoFechaLong) FROM ProyectoHisto p WHERE p.proyectoId = ?1 AND p.proyectoHistoAct = ?2 GROUP BY p.proyectoId")
	Long ultimoCambio(UUID proyectoId, Boolean proyectoHistoAct);

}
