/**
 * 
 */
package com.sictel.gestion.proyecto.business.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.sictel.gestion.proyecto.business.entitie.Flujo;

/**
 * @author Uriel Castro ucastro@sictel.com
 *
 */
public interface FlujoRepository extends JpaRepository<Flujo, Short> {

	@Query("SELECT f FROM Flujo f WHERE f.proyectoTipo = ?1 AND f.flujoAct = ?2 ORDER BY f.flujoOrd ASC LIMIT 1")
	Flujo flujo(String proyectoTipo, Boolean flujoAct);

	@Query("SELECT f FROM Flujo f WHERE f.flujoTipo = ?1 AND f.flujoOrd = ?2 AND f.flujoAct = ?3 ORDER BY f.flujoId ASC LIMIT 1")
	Flujo flujo(String flujoTipo, Short flujoOrd, Boolean flujoAct);

	@Query("SELECT f FROM Flujo f WHERE f.flujoNomb = ?1 AND f.flujoAct = ?2 ORDER BY f.flujoOrd ASC LIMIT 1")
	Flujo flujoNombre(String flujoNomb, Boolean flujoAct);

}
