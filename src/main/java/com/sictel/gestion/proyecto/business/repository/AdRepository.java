/**
 * 
 */
package com.sictel.gestion.proyecto.business.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.sictel.gestion.proyecto.business.entitie.Ad;

/**
 * @author Uriel Castro ucastro@sictel.com
 *
 */
public interface AdRepository extends JpaRepository<Ad, String> {

	@Query("SELECT a FROM Ad a WHERE a.adEmail= ?1")
	List<Ad> buscarAdId(String adEmail);

	@Query("SELECT a FROM Ad a WHERE a.adEmail IS NOT NULL ORDER BY a.adEmail")
	List<Ad> emails();

}
