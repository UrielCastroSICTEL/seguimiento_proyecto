/**
 * 
 */
package com.sictel.gestion.proyecto.business.entitie;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * @author Uriel Castro ucastro@sictel.com
 *
 */
@Entity
@Table(name = "acuerdo")
public class Acuerdo {

	@Id
	@Column(name = "`acuerdoId`")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long acuerdoId;

	@Column(name = "`minutaId`")
	private Long minutaId;

	@Column(name = "`acuerdoFechLong`")
	private Long acuerdoFechLong;

	@Column(name = "`acuerdoOrd`")
	private Short acuerdoOrd;

	@Column(name = "`acuerdoText`")
	private String acuerdoText;

	@Column(name = "`acuerdoAct`")
	private Boolean acuerdoAct;

	/**
	 * @return the acuerdoId
	 */
	public Long getAcuerdoId() {
		return acuerdoId;
	}

	/**
	 * @param acuerdoId the acuerdoId to set
	 */
	public void setAcuerdoId(Long acuerdoId) {
		this.acuerdoId = acuerdoId;
	}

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
	 * @return the acuerdoFechLong
	 */
	public Long getAcuerdoFechLong() {
		return acuerdoFechLong;
	}

	/**
	 * @param acuerdoFechLong the acuerdoFechLong to set
	 */
	public void setAcuerdoFechLong(Long acuerdoFechLong) {
		this.acuerdoFechLong = acuerdoFechLong;
	}

	/**
	 * @return the acuerdoOrd
	 */
	public Short getAcuerdoOrd() {
		return acuerdoOrd;
	}

	/**
	 * @param acuerdoOrd the acuerdoOrd to set
	 */
	public void setAcuerdoOrd(Short acuerdoOrd) {
		this.acuerdoOrd = acuerdoOrd;
	}

	/**
	 * @return the acuerdoText
	 */
	public String getAcuerdoText() {
		return acuerdoText;
	}

	/**
	 * @param acuerdoText the acuerdoText to set
	 */
	public void setAcuerdoText(String acuerdoText) {
		this.acuerdoText = acuerdoText;
	}

	/**
	 * @return the acuerdoAct
	 */
	public Boolean getAcuerdoAct() {
		return acuerdoAct;
	}

	/**
	 * @param acuerdoAct the acuerdoAct to set
	 */
	public void setAcuerdoAct(Boolean acuerdoAct) {
		this.acuerdoAct = acuerdoAct;
	}

}
