/**
 * 
 */
package com.sictel.gestion.proyecto.business.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.sictel.gestion.proyecto.business.entitie.Proyecto;

/**
 * @author Uriel Castro ucastro@sictel.com
 *
 */
public interface ProyectoRepository extends JpaRepository<Proyecto, UUID> {

	@Query("SELECT p FROM Proyecto p WHERE p.proyectoStatus = ?1 AND p.proyectoAct = ?2")
	List<Proyecto> proyectos(String proyectoStatus, Boolean proyectoAct);

	@Query("SELECT p FROM Proyecto p WHERE p.proyectoAct = ?1")
	List<Proyecto> proyectos(Boolean proyectoAct);

	@Query("SELECT p FROM Proyecto p WHERE p.proyectoAct IS TRUE AND p.proyectoStatus = 'ACTIVO'")
	List<Proyecto> proyectosActivos();

	@Query("SELECT DISTINCT(p.proyectoResp) FROM Proyecto p WHERE p.proyectoAct IS TRUE")
	List<String> responsables();

	@Query("SELECT p FROM Proyecto p WHERE p.proyectoAct IS TRUE")
	List<Proyecto> proyectosResponsable(String empleadoId);

	@Query("SELECT p FROM Proyecto p WHERE p.proyectoAct = ?1 AND p.proyectoTeamId IS NULL AND p.proyectoGrupoId IS NOT NULL")
	List<Proyecto> gruposPendientes(Boolean proyectoAct);

	@Query("SELECT p FROM Proyecto p WHERE p.proyectoAct = ?1 AND p.proyectoTeamId IS NOT NULL AND p.proyectoGrupoId IS NOT NULL AND p.proyectoMemAdd IS FALSE")
	List<Proyecto> integrantesPendientes(Boolean proyectoAct);
	
	@Query("SELECT p FROM Proyecto p WHERE p.proyectoAct = ?1 AND p.proyectoTeamId IS NOT NULL AND p.proyectoShareUrl IS NULL")
	List<Proyecto> linkPendientes(Boolean proyectoAct);

	@Query("SELECT p FROM Proyecto p WHERE p.proyectoAct = ?1 AND p.proyectoTapId IS NULL AND p.proyectoPlannerId IS NOT NULL")
	List<Proyecto> pestaPendientes(Boolean proyectoAct);

	@Query("SELECT COUNT(p.proyectoId) FROM Proyecto p WHERE p.proyectoAct IS TRUE AND p.proyectoStatus = 'ACTIVO'")
	Integer proysActivos();

	@Query("SELECT COUNT(p.proyectoId) FROM Proyecto p WHERE p.proyectoAct IS TRUE AND p.proyectoStatus = 'ELIMINADO'")
	Integer proysEliminados();

	@Query("SELECT p FROM Proyecto p WHERE p.proyectoIden = ?1")
	List<Proyecto> iden(String proyectoIden);

}
