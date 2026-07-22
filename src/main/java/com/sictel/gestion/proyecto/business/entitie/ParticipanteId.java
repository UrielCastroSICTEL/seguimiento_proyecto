/**
 * 
 */
package com.sictel.gestion.proyecto.business.entitie;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

/**
 * @author Uriel Castro ucastro@sictel.com
 *
 */
@Embeddable
public class ParticipanteId {

	@Column(name = "`proyectoHistoId`")
	private Long proyectoHistoId;

	@Column(name = "`empleadoId`")
	private String empleadoId;

	/**
	 * @return the proyectoHistoId
	 */
	public Long getProyectoHistoId() {
		return proyectoHistoId;
	}

	/**
	 * @param proyectoHistoId the proyectoHistoId to set
	 */
	public void setProyectoHistoId(Long proyectoHistoId) {
		this.proyectoHistoId = proyectoHistoId;
	}

	/**
	 * @return the empleadoId
	 */
	public String getEmpleadoId() {
		return empleadoId;
	}

	/**
	 * @param empleadoId the empleadoId to set
	 */
	public void setEmpleadoId(String empleadoId) {
		this.empleadoId = empleadoId;
	}

	@Override
	public int hashCode() {
		return empleadoId.toString().concat(proyectoHistoId.toString()).hashCode();
	}

	@Override
	public boolean equals(Object obj) {
		if (obj instanceof ParticipanteId) {
			ParticipanteId objId = (ParticipanteId) obj;
			return objId.empleadoId.equals(empleadoId) && objId.proyectoHistoId == proyectoHistoId;
		} else {
			return false;
		}
	}

}
