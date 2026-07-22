/**
 * 
 */
package com.sictel.gestion.proyecto.business.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.sictel.gestion.proyecto.business.entitie.Acuerdo;

/**
 * @author Uriel Castro ucastro@sictel.com
 *
 */
public interface AcuerdoRepository extends JpaRepository<Acuerdo, Long> {
	
	@Query("SELECT a FROM Acuerdo a WHERE a.minutaId = ?1 AND a.acuerdoAct = ?2 ORDER BY a.acuerdoOrd ASC")
	List<Acuerdo> acuerdos(Long minutaId, Boolean acuerdoAct);

}
