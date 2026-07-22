/**
 * 
 */
package com.sictel.gestion.proyecto.business.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.sictel.gestion.proyecto.business.entitie.Participante;
import com.sictel.gestion.proyecto.business.entitie.ParticipanteId;

/**
 * @author Uriel Castro ucastro@sictel.com
 *
 */
public interface ParticipanteRepository extends JpaRepository<Participante, ParticipanteId> {

	@Query("SELECT DISTINCT(p.participanteCargo) FROM Participante p")
	List<String> cargos();

}
