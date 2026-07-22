/**
 * 
 */
package com.sictel.gestion.proyecto.business.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.sictel.gestion.proyecto.business.entitie.Documento;

/**
 * @author Uriel Castro ucastro@sictel.com
 *
 */
public interface DocumentoRepository extends JpaRepository<Documento, UUID> {

	@Query("SELECT COUNT(d.documentoId) FROM Documento d WHERE d.documentoFile IS NULL AND d.documentoAct = ?1")
	Integer pendientes(Boolean documentoAct);

	@Query("SELECT COUNT(d.documentoId) FROM Documento d WHERE d.documentoFile IS NULL AND d.proyectoId = ?1 AND d.documentoAct = ?2")
	Integer pendientes(UUID proyectoId, Boolean documentoAct);

	@Query("SELECT d FROM Documento d WHERE d.proyectoId = ?1 AND d.documentoTipo = ?2 AND d.documentoAct = ?3 ORDER BY d.documentoFechaLong DESC LIMIT 1")
	Documento documento(UUID proyectoId, String documentoTipo, Boolean documentoAct);

	@Query("SELECT d FROM Documento d WHERE d.proyectoId = ?1 AND d.documentoTipo = ?2 AND d.documentoAct = ?3 ORDER BY d.documentoFechaLong")
	List<Documento> documentos(UUID proyectoId, String documentoTipo, Boolean documentoAct);

	@Query("SELECT d FROM Documento d WHERE d.documentoFile IS NULL AND d.documentoTipo = ?1 AND d.documentoAct = ?2")
	List<Documento> sowsNo(String documentoTipo, Boolean documentoAct);

}
