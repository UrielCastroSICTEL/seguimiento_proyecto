/**
 * 
 */
package com.sictel.gestion.proyecto.business.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.sictel.gestion.proyecto.business.entitie.MinutaActivi;

/**
 * @author Uriel Castro ucastro@sictel.com
 *
 */
public interface MinutaActiviRepository extends JpaRepository<MinutaActivi, Long> {

	@Query("SELECT m FROM MinutaActivi m WHERE m.minutaId = ?1 AND m.actividadAct = ?2 ORDER BY m.actividadOrd ASC")
	List<MinutaActivi> actividades(Long minutaId, Boolean actividadAct);

}
