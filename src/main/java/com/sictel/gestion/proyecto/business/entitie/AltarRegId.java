/**
 * 
 */
package com.sictel.gestion.proyecto.business.entitie;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

/**
 * @author Uriel Castro ucastro@sictel.com
 *
 */
@Embeddable
public class AltarRegId {

	@Column(name = "`altaId`")
	private UUID altaId;

	@Column(name = "`registroId`")
	private Short registroId;

	/**
	 * 
	 */
	public AltarRegId() {
		super();
	}

	/**
	 * @param altaId
	 * @param registroId
	 */
	public AltarRegId(UUID altaId, Short registroId) {
		super();
		this.altaId = altaId;
		this.registroId = registroId;
	}

	/**
	 * @return the altaId
	 */
	public UUID getAltaId() {
		return altaId;
	}

	/**
	 * @param altaId the altaId to set
	 */
	public void setAltaId(UUID altaId) {
		this.altaId = altaId;
	}

	/**
	 * @return the registroId
	 */
	public Short getRegistroId() {
		return registroId;
	}

	/**
	 * @param registroId the registroId to set
	 */
	public void setRegistroId(Short registroId) {
		this.registroId = registroId;
	}

	@Override
	public int hashCode() {
		return altaId.toString().concat(registroId.toString()).hashCode();
	}

	@Override
	public boolean equals(Object obj) {
		if (obj instanceof AltarRegId) {
			AltarRegId objId = (AltarRegId) obj;
			return objId.altaId.equals(altaId) && objId.registroId == registroId;
		} else {
			return false;
		}
	}

}
