/**
 * 
 */
package com.sictel.gestion.proyecto.business.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.sictel.gestion.proyecto.business.entitie.Agenda;

/**
 * @author Uriel Castro ucastro@sictel.com
 *
 */
public interface AgendaRepository extends JpaRepository<Agenda, Long> {

	@Query("SELECT a FROM Agenda a WHERE a.minutaId = ?1 AND a.actividadAct = ?2 ORDER BY a.actividadOrd ASC")
	List<Agenda> actividades(Long minutaId, Boolean actividadAct);

}
