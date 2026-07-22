/**
 * 
 */
package com.sictel.gestion.proyecto.business.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.sictel.gestion.proyecto.business.entitie.Junta;

/**
 * @author Uriel Castro ucastro@sictel.com
 *
 */
public interface JuntaRepository extends JpaRepository<Junta, Long> {

	@Query("SELECT j FROM Junta j WHERE j.proyectoId = ?1 AND j.juntaAct = ?2 AND j.minutaId IS NULL")
	List<Junta> juntasActi(UUID proyectoId, Boolean juntaAct);

	@Query("SELECT j FROM Junta j WHERE j.proyectoId = ?1 AND j.juntaAct = ?2 AND j.minutaId IS NOT NULL")
	List<Junta> juntasNoActi(UUID proyectoId, Boolean juntaAct);

	@Query("SELECT j FROM Junta j WHERE j.proyectoId = ?1 AND j.juntaFechLong >= ?2 AND j.juntaAct = ?3 AND j.minutaId IS NULL")
	List<Junta> juntasActu(UUID proyectoId, Long juntaFechLong, Boolean juntaAct);

	@Query("SELECT j FROM Junta j WHERE j.juntaFechLong >= ?1 AND j.juntaAct = ?2 AND j.minutaId IS NULL")
	List<Junta> juntasActu(Long juntaFechLong, Boolean juntaAct);

	@Query("SELECT COUNT(j.juntaCon) FROM Junta j WHERE j.proyectoId = ?1 AND j.juntaAct = ?2")
	Integer consecutivo(UUID proyectoId, Boolean juntaAct);

	@Query("SELECT j FROM Junta j WHERE j.proyectoId = ?1 AND j.juntaAct = ?2 ORDER BY j.flujoId ASC")
	List<Junta> juntas(UUID proyectoId, Boolean juntaAct);

	@Query("SELECT MAX(j.juntaCreaLong) FROM Junta j WHERE j.proyectoId = ?1 AND j.juntaAct = ?2 GROUP BY j.proyectoId")
	Long ultimoCambio(UUID proyectoId, Boolean juntaAct);

}
