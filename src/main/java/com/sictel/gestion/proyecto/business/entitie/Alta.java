/**
 * 
 */
package com.sictel.gestion.proyecto.business.entitie;

import java.util.Date;
import java.util.List;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

/**
 * @author Uriel Castro ucastro@sictel.com
 *
 */
@Entity
@Table(name = "alta")
public class Alta {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "`altaId`", columnDefinition = "UUID", updatable = false, nullable = false)
	private UUID altaId;

	@Column(name = "`altaCrea`")
	private String altaCrea;

	@Column(name = "`altaFecha`", columnDefinition = "DATE")
	private Date altaFecha;

	@Column(name = "`altaFechaLong`")
	private Long altaFechaLong;

	@Column(name = "`altaIdSap`")
	private String altaIdSap;

	@Column(name = "`altaNomb`")
	private String altaNomb;

	@Column(name = "`altaStatus`")
	private String altaStatus;

	@Column(name = "`altaResp`")
	private String altaResp;

	@Column(name = "`altaParti`")
	private String altaParti;

	@Column(name = "`altaAct`")
	private Boolean altaAct;

	@Column(name = "`proyectoId`")
	private UUID proyectoId;

	@OneToMany(fetch = FetchType.EAGER)
	@JoinColumn(name = "`altaId`", referencedColumnName = "`altaId`", insertable = false, updatable = false)
	List<AltaReg> AltaRegs;

	@JoinColumn(name = "`altaCrea`", insertable = false, updatable = false)
	@OneToOne(fetch = FetchType.EAGER)
	private Empleado crea;

	@JoinColumn(name = "`altaResp`", insertable = false, updatable = false)
	@OneToOne(fetch = FetchType.EAGER)
	private Empleado responsable;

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
	 * @return the altaCrea
	 */
	public String getAltaCrea() {
		return altaCrea;
	}

	/**
	 * @param altaCrea the altaCrea to set
	 */
	public void setAltaCrea(String altaCrea) {
		this.altaCrea = altaCrea;
	}

	/**
	 * @return the altaFecha
	 */
	public Date getAltaFecha() {
		return altaFecha;
	}

	/**
	 * @param altaFecha the altaFecha to set
	 */
	public void setAltaFecha(Date altaFecha) {
		this.altaFecha = altaFecha;
	}

	/**
	 * @return the altaFechaLong
	 */
	public Long getAltaFechaLong() {
		return altaFechaLong;
	}

	/**
	 * @param altaFechaLong the altaFechaLong to set
	 */
	public void setAltaFechaLong(Long altaFechaLong) {
		this.altaFechaLong = altaFechaLong;
	}

	/**
	 * @return the altaIdSap
	 */
	public String getAltaIdSap() {
		return altaIdSap;
	}

	/**
	 * @param altaIdSap the altaIdSap to set
	 */
	public void setAltaIdSap(String altaIdSap) {
		this.altaIdSap = altaIdSap;
	}

	/**
	 * @return the altaNomb
	 */
	public String getAltaNomb() {
		return altaNomb;
	}

	/**
	 * @param altaNomb the altaNomb to set
	 */
	public void setAltaNomb(String altaNomb) {
		this.altaNomb = altaNomb;
	}

	/**
	 * @return the altaStatus
	 */
	public String getAltaStatus() {
		return altaStatus;
	}

	/**
	 * @param altaStatus the altaStatus to set
	 */
	public void setAltaStatus(String altaStatus) {
		this.altaStatus = altaStatus;
	}

	/**
	 * @return the altaResp
	 */
	public String getAltaResp() {
		return altaResp;
	}

	/**
	 * @param altaResp the altaResp to set
	 */
	public void setAltaResp(String altaResp) {
		this.altaResp = altaResp;
	}

	/**
	 * @return the altaParti
	 */
	public String getAltaParti() {
		return altaParti;
	}

	/**
	 * @param altaParti the altaParti to set
	 */
	public void setAltaParti(String altaParti) {
		this.altaParti = altaParti;
	}

	/**
	 * @return the altaAct
	 */
	public Boolean getAltaAct() {
		return altaAct;
	}

	/**
	 * @param altaAct the altaAct to set
	 */
	public void setAltaAct(Boolean altaAct) {
		this.altaAct = altaAct;
	}

	/**
	 * @return the altaRegs
	 */
	public List<AltaReg> getAltaRegs() {
		return AltaRegs;
	}

	/**
	 * @param altaRegs the altaRegs to set
	 */
	public void setAltaRegs(List<AltaReg> altaRegs) {
		AltaRegs = altaRegs;
	}

	/**
	 * @return the crea
	 */
	public Empleado getCrea() {
		return crea;
	}

	/**
	 * @param crea the crea to set
	 */
	public void setCrea(Empleado crea) {
		this.crea = crea;
	}

	/**
	 * @return the responsable
	 */
	public Empleado getResponsable() {
		return responsable;
	}

	/**
	 * @param responsable the responsable to set
	 */
	public void setResponsable(Empleado responsable) {
		this.responsable = responsable;
	}

	/**
	 * @return the proyectoId
	 */
	public UUID getProyectoId() {
		return proyectoId;
	}

	/**
	 * @param proyectoId the proyectoId to set
	 */
	public void setProyectoId(UUID proyectoId) {
		this.proyectoId = proyectoId;
	}

}
