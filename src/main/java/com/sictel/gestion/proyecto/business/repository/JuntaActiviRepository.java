/**
 * 
 */
package com.sictel.gestion.proyecto.business.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.sictel.gestion.proyecto.business.entitie.JuntaActivi;

/**
 * @author Uriel Castro ucastro@sictel.com
 *
 */
public interface JuntaActiviRepository extends JpaRepository<JuntaActivi, Long> {

	@Query("SELECT j FROM JuntaActivi j WHERE j.juntaId = ?1 AND j.actividadAct = ?2 ORDER BY j.actividadOrd ASC")
	List<JuntaActivi> actividades(Long juntaId, Boolean juntaAct);

}
