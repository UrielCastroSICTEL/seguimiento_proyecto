/**
 * 
 */
package com.sictel.gestion.proyecto.business.entitie;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * @author Uriel Castro ucastro@sictel.com
 *
 */
@Entity
@Table(name = "registro")
public class Registro {

	@Id
	@Column(name = "`registroId`")
	private Short registroId;

	@Column(name = "`registroOrd`")
	private Short registroOrd;

	@Column(name = "`registroNomb`")
	private String registroNomb;

	@Column(name = "`registroAct`")
	private Boolean registroAct;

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

	/**
	 * @return the registroOrd
	 */
	public Short getRegistroOrd() {
		return registroOrd;
	}

	/**
	 * @param registroOrd the registroOrd to set
	 */
	public void setRegistroOrd(Short registroOrd) {
		this.registroOrd = registroOrd;
	}

	/**
	 * @return the registroNomb
	 */
	public String getRegistroNomb() {
		return registroNomb;
	}

	/**
	 * @param registroNomb the registroNomb to set
	 */
	public void setRegistroNomb(String registroNomb) {
		this.registroNomb = registroNomb;
	}

	/**
	 * @return the registroAct
	 */
	public Boolean getRegistroAct() {
		return registroAct;
	}

	/**
	 * @param registroAct the registroAct to set
	 */
	public void setRegistroAct(Boolean registroAct) {
		this.registroAct = registroAct;
	}

}
