/**
 * 
 */
package com.sictel.gestion.proyecto.business.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.sictel.gestion.proyecto.business.entitie.Alta;

/**
 * @author Uriel Castro ucastro@sictel.com
 *
 */
public interface AltaRepository extends JpaRepository<Alta, UUID> {



	@Query("SELECT COUNT(a.altaId) FROM Alta a WHERE a.altaStatus = 'ACTIVO' AND a.altaAct IS TRUE AND a.proyectoId IS NULL")
	Integer proysActivos();	

	@Query("SELECT a FROM Alta a WHERE a.altaStatus = ?1 AND a.altaAct = ?2 AND a.proyectoId IS NULL")
	List<Alta> proyectosActivos(String altaStatus, Boolean altaAct);

	@Query("SELECT a FROM Alta a WHERE a.proyectoId = ?1 ORDER BY a.altaFechaLong DESC LIMIT 1")
	Alta alta(UUID proyectoId);

	@Query("SELECT a FROM Alta a WHERE a.altaStatus = 'ACTIVO' AND a.altaAct IS TRUE AND a.proyectoId IS NULL AND a.altaIdSap IS NOT NULL")
	List<Alta> proyectosActivos();

	

}
