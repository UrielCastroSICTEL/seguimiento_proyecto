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
public class AsistenteId {

	@Column(name = "`minutaId`")
	private Long minutaId;

	@Column(name = "`empleadoId`")
	private String empleadoId;

	/**
	 * @return the minutaId
	 */
	public Long getMinutaId() {
		return minutaId;
	}

	/**
	 * @param minutaId the minutaId to set
	 */
	public void setMinutaId(Long minutaId) {
		this.minutaId = minutaId;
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
		return minutaId.toString().concat(empleadoId.toString()).hashCode();
	}

	@Override
	public boolean equals(Object obj) {
		if (obj instanceof AsistenteId) {
			AsistenteId objId = (AsistenteId) obj;
			return objId.minutaId == minutaId && objId.empleadoId.equals(empleadoId);
		} else {
			return false;
		}
	}

}
