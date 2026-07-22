/**
 * 
 */
package com.sictel.gestion.proyecto.business.entitie;

import java.util.Date;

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
@Table(name = "compromiso")
public class Compromiso {

	@Id
	@Column(name = "`compromisoId`")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long compromisoId;

	@Column(name = "`minutaId`")
	private Long minutaId;

	@Column(name = "`compromisoFechLong`")
	private Long compromisoFechLong;

	@Column(name = "`compromisoTaskId`")
	private String compromisoTaskId;

	@Column(name = "`compromisoOrd`")
	private Short compromisoOrd;

	@Column(name = "`compromisoText`")
	private String compromisoText;

	@Column(name = "`compromisoIni`", columnDefinition = "DATE")
	private Date compromisoIni;

	@Column(name = "`compromisoFin`", columnDefinition = "DATE")
	private Date compromisoFin;

	@Column(name = "`compromisoResp`")
	private String compromisoResp;

	@Column(name = "`compromisoAct`")
	private Boolean compromisoAct;

	/**
	 * @return the compromisoId
	 */
	public Long getCompromisoId() {
		return compromisoId;
	}

	/**
	 * @param compromisoId the compromisoId to set
	 */
	public void setCompromisoId(Long compromisoId) {
		this.compromisoId = compromisoId;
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
	 * @return the compromisoFechLong
	 */
	public Long getCompromisoFechLong() {
		return compromisoFechLong;
	}

	/**
	 * @param compromisoFechLong the compromisoFechLong to set
	 */
	public void setCompromisoFechLong(Long compromisoFechLong) {
		this.compromisoFechLong = compromisoFechLong;
	}

	/**
	 * @return the compromisoTaskId
	 */
	public String getCompromisoTaskId() {
		return compromisoTaskId;
	}

	/**
	 * @param compromisoTaskId the compromisoTaskId to set
	 */
	public void setCompromisoTaskId(String compromisoTaskId) {
		this.compromisoTaskId = compromisoTaskId;
	}

	/**
	 * @return the compromisoOrd
	 */
	public Short getCompromisoOrd() {
		return compromisoOrd;
	}

	/**
	 * @param compromisoOrd the compromisoOrd to set
	 */
	public void setCompromisoOrd(Short compromisoOrd) {
		this.compromisoOrd = compromisoOrd;
	}

	/**
	 * @return the compromisoText
	 */
	public String getCompromisoText() {
		return compromisoText;
	}

	/**
	 * @param compromisoText the compromisoText to set
	 */
	public void setCompromisoText(String compromisoText) {
		this.compromisoText = compromisoText;
	}

	/**
	 * @return the compromisoIni
	 */
	public Date getCompromisoIni() {
		return compromisoIni;
	}

	/**
	 * @param compromisoIni the compromisoIni to set
	 */
	public void setCompromisoIni(Date compromisoIni) {
		this.compromisoIni = compromisoIni;
	}

	/**
	 * @return the compromisoFin
	 */
	public Date getCompromisoFin() {
		return compromisoFin;
	}

	/**
	 * @param compromisoFin the compromisoFin to set
	 */
	public void setCompromisoFin(Date compromisoFin) {
		this.compromisoFin = compromisoFin;
	}

	/**
	 * @return the compromisoResp
	 */
	public String getCompromisoResp() {
		return compromisoResp;
	}

	/**
	 * @param compromisoResp the compromisoResp to set
	 */
	public void setCompromisoResp(String compromisoResp) {
		this.compromisoResp = compromisoResp;
	}

	/**
	 * @return the compromisoAct
	 */
	public Boolean getCompromisoAct() {
		return compromisoAct;
	}

	/**
	 * @param compromisoAct the compromisoAct to set
	 */
	public void setCompromisoAct(Boolean compromisoAct) {
		this.compromisoAct = compromisoAct;
	}

}
