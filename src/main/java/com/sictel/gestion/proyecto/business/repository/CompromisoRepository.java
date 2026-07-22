/**
 * 
 */
package com.sictel.gestion.proyecto.business.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.sictel.gestion.proyecto.business.entitie.Compromiso;

/**
 * @author Uriel Castro ucastro@sictel.com
 *
 */
public interface CompromisoRepository extends JpaRepository<Compromiso, Long> {
	
	@Query("SELECT c FROM Compromiso c WHERE c.minutaId = ?1 AND c.compromisoAct = ?2 ORDER BY c.compromisoOrd ASC")
	List<Compromiso> compromisos(Long minutaId, Boolean actividadAct);

}
