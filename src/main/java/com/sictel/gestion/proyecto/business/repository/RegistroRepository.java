/**
 * 
 */
package com.sictel.gestion.proyecto.business.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.sictel.gestion.proyecto.business.entitie.Registro;

/**
 * @author Uriel Castro ucastro@sictel.com
 *
 */
public interface RegistroRepository extends JpaRepository<Registro, Short> {

	@Query("SELECT r FROM Registro r WHERE r.registroAct = ?1 ORDER BY r.registroOrd ASC")
	List<Registro> registros(Boolean registroAct);

}
