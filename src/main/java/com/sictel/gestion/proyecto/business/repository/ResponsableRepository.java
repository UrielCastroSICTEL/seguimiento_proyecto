/**
 * 
 */
package com.sictel.gestion.proyecto.business.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.sictel.gestion.proyecto.business.entitie.Responsable;


/**
 * @author Uriel Castro ucastro@sictel.com
 *
 */
public interface ResponsableRepository extends JpaRepository<Responsable, String> {

	@Query("SELECT r FROM Responsable r WHERE r.responsableId = ?1 AND r.responsableAct = true")
	List<Responsable> buscarResponsableId(String responsableId);

	@Query("SELECT r FROM Responsable r WHERE r.responsableAct = ?1")
	List<Responsable> responsables(Boolean responsableAct);

	@Query("SELECT r FROM Responsable r WHERE r.rolId = ?1 AND r.responsableAct = ?2")
	List<Responsable> responsables(String rolId, Boolean responsableAct);

}
