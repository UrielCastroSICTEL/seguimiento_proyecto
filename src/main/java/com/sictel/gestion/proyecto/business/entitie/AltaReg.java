/**
 * 
 */
package com.sictel.gestion.proyecto.business.entitie;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

/**
 * @author Uriel Castro ucastro@sictel.com
 *
 */
@Entity
@Table(name = "alta_reg")
public class AltaReg {

	@EmbeddedId
	private AltarRegId altarRegId;

	@Column(name = "`registroVal`")
	private String registroVal;

	@JoinColumn(name = "`registroId`", insertable = false, updatable = false)
	@OneToOne(fetch = FetchType.EAGER)
	private Registro registro;

	@JoinColumn(name = "`altaId`", insertable = false, updatable = false)
	@OneToOne(fetch = FetchType.EAGER)
	private Alta alta;

	/**
	 * @return the altarRegId
	 */
	public AltarRegId getAltarRegId() {
		return altarRegId;
	}

	/**
	 * @param altarRegId the altarRegId to set
	 */
	public void setAltarRegId(AltarRegId altarRegId) {
		this.altarRegId = altarRegId;
	}

	/**
	 * @return the registroVal
	 */
	public String getRegistroVal() {
		return registroVal;
	}

	/**
	 * @param registroVal the registroVal to set
	 */
	public void setRegistroVal(String registroVal) {
		this.registroVal = registroVal;
	}

	/**
	 * @return the registro
	 */
	public Registro getRegistro() {
		return registro;
	}

	/**
	 * @param registro the registro to set
	 */
	public void setRegistro(Registro registro) {
		this.registro = registro;
	}

	/**
	 * @return the alta
	 */
	public Alta getAlta() {
		return alta;
	}

	/**
	 * @param alta the alta to set
	 */
	public void setAlta(Alta alta) {
		this.alta = alta;
	}

}
