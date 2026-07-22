/**
 * 
 */
package com.sictel.gestion.proyecto.business.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.sictel.gestion.proyecto.business.entitie.AltaReg;
import com.sictel.gestion.proyecto.business.entitie.AltarRegId;

/**
 * @author Uriel Castro ucastro@sictel.com
 *
 */
public interface AltaRegRepository extends JpaRepository<AltaReg, AltarRegId> {

	
	@Query("SELECT DISTINCT(a.registroVal) FROM AltaReg a WHERE a.altarRegId.registroId = ?1 ORDER BY a.registroVal ASC")
	List<String> catalogo(Short registroId);

}
