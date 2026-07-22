/**
 * 
 */
package com.sictel.gestion.proyecto.business.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.sictel.gestion.proyecto.business.entitie.Item;

/**
 * @author Uriel Castro ucastro@sictel.com
 *
 */
public interface ItemRepository extends JpaRepository<Item, UUID> {

	@Query("SELECT i FROM Item i WHERE i.documentoId = ?1 AND i.itemFechaLong = ?2")
	List<Item> ultimos(UUID documentoId, Long itemFechaLong);

	@Query("SELECT MAX(i.itemFechaLong) FROM Item i WHERE i.documentoId = ?1 AND i.itemAct = ?2 GROUP BY i.documentoId")
	Long ultimoCambio(UUID documentoId, Boolean itemAct);

	@Query("SELECT DISTINCT(i.itemFechaLong) FROM Item i WHERE i.documentoId = ?1 AND i.itemAct = ?2 ORDER BY i.itemFechaLong DESC")
	List<Long> fechas(UUID documentoId, Boolean itemAct);

}
