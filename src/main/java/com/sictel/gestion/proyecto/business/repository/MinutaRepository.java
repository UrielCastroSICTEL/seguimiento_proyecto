/**
 * 
 */
package com.sictel.gestion.proyecto.business.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.sictel.gestion.proyecto.business.entitie.Minuta;

/**
 * @author Uriel Castro ucastro@sictel.com
 *
 */
public interface MinutaRepository extends JpaRepository<Minuta, Long> {

	@Query("SELECT COUNT(m.minutaCon) FROM Minuta m WHERE m.proyectoId = ?1  AND m.minutaAct = ?2")
	Integer consecutivo(UUID proyectoId, Boolean minutaAct);

}
