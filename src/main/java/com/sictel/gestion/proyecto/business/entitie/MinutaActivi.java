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
@Table(name = "minuta_acti")
public class MinutaActivi {

	@Id
	@Column(name = "`actividadId`")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long actividadId;

	@Column(name = "`minutaId`")
	private Long minutaId;

	@Column(name = "`actividadFechLong`")
	private Long actividadFechLong;

	@Column(name = "`actividadOrd`")
	private Short actividadOrd;

	@Column(name = "`actividadText`")
	private String actividadText;

	@Column(name = "`actividadRevi`")
	private Boolean actividadRevi;

	@Column(name = "`actividadAct`")
	private Boolean actividadAct;

	/**
	 * @return the actividadId
	 */
	public Long getActividadId() {
		return actividadId;
	}

	/**
	 * @param actividadId the actividadId to set
	 */
	public void setActividadId(Long actividadId) {
		this.actividadId = actividadId;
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
	 * @return the actividadFechLong
	 */
	public Long getActividadFechLong() {
		return actividadFechLong;
	}

	/**
	 * @param actividadFechLong the actividadFechLong to set
	 */
	public void setActividadFechLong(Long actividadFechLong) {
		this.actividadFechLong = actividadFechLong;
	}

	/**
	 * @return the actividadOrd
	 */
	public Short getActividadOrd() {
		return actividadOrd;
	}

	/**
	 * @param actividadOrd the actividadOrd to set
	 */
	public void setActividadOrd(Short actividadOrd) {
		this.actividadOrd = actividadOrd;
	}

	/**
	 * @return the actividadText
	 */
	public String getActividadText() {
		return actividadText;
	}

	/**
	 * @param actividadText the actividadText to set
	 */
	public void setActividadText(String actividadText) {
		this.actividadText = actividadText;
	}

	/**
	 * @return the actividadRevi
	 */
	public Boolean getActividadRevi() {
		return actividadRevi;
	}

	/**
	 * @param actividadRevi the actividadRevi to set
	 */
	public void setActividadRevi(Boolean actividadRevi) {
		this.actividadRevi = actividadRevi;
	}

	/**
	 * @return the actividadAct
	 */
	public Boolean getActividadAct() {
		return actividadAct;
	}

	/**
	 * @param actividadAct the actividadAct to set
	 */
	public void setActividadAct(Boolean actividadAct) {
		this.actividadAct = actividadAct;
	}

}
