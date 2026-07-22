/**
 * 
 */
package com.sictel.gestion.proyecto.business.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.sictel.gestion.proyecto.business.entitie.Asistente;
import com.sictel.gestion.proyecto.business.entitie.AsistenteId;

/**
 * @author Uriel Castro ucastro@sictel.com
 *
 */
public interface AsistenteRepository extends JpaRepository<Asistente, AsistenteId> {

	@Query("SELECT a FROM Asistente a WHERE a.asistenteId.minutaId = ?1 AND a.asistenteAct = ?2")
	List<Asistente> asistentes(Long minutaId, Boolean asistenteAct);

}
