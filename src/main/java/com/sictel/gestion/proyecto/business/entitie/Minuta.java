/**
 * 
 */
package com.sictel.gestion.proyecto.business.entitie;

import java.sql.Time;
import java.util.Date;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

/**
 * @author Uriel Castro ucastro@sictel.com
 *
 */
@Entity
@Table(name = "minuta")
public class Minuta {

	@Id
	@Column(name = "`minutaId`")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long minutaId;

	@Column(name = "`proyectoId`")
	private UUID proyectoId;

	@Column(name = "`juntaId`")
	private Long juntaId;

	@Column(name = "`minutaDepositId`")
	private String minutaDepositId;

	@Column(name = "`minutaCon`")
	private Short minutaCon;

	@Column(name = "`flujoId`")
	private Short flujoId;

	@Column(name = "`minutaCrea`")
	private String minutaCrea;

	@Column(name = "`minutaNomb`")
	private String minutaNomb;

	@Column(name = "`minutaDurac`")
	private Integer minutaDurac;

	@Column(name = "`minutaFecha`", columnDefinition = "DATE")
	private Date minutaFecha;

	@Column(name = "`minutaFechLong`")
	private Long minutaFechLong;

	@Column(name = "`minutaCreaLong`")
	private Long minutaCreaLong;

	@Column(name = "`minutaIni`", columnDefinition = "TIME")
	private Time minutaIni;

	@Column(name = "`minutaFin`", columnDefinition = "TIME")
	private Time minutaFin;

	@Column(name = "`minutaObs`")
	private String minutaObs;

	@Column(name = "`minutaObj`")
	private String minutaObj;

	@Column(name = "`minutaAct`")
	private Boolean minutaAct;

	@JoinColumn(name = "`minutaCrea`", insertable = false, updatable = false)
	@OneToOne(fetch = FetchType.EAGER)
	private Empleado empleado;

	@JoinColumn(name = "`proyectoId`", insertable = false, updatable = false)
	@OneToOne(fetch = FetchType.EAGER)
	private Proyecto proyecto;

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

	/**
	 * @return the juntaId
	 */
	public Long getJuntaId() {
		return juntaId;
	}

	/**
	 * @param juntaId the juntaId to set
	 */
	public void setJuntaId(Long juntaId) {
		this.juntaId = juntaId;
	}

	/**
	 * @return the minutaDepositId
	 */
	public String getMinutaDepositId() {
		return minutaDepositId;
	}

	/**
	 * @param minutaDepositId the minutaDepositId to set
	 */
	public void setMinutaDepositId(String minutaDepositId) {
		this.minutaDepositId = minutaDepositId;
	}

	/**
	 * @return the minutaCon
	 */
	public Short getMinutaCon() {
		return minutaCon;
	}

	/**
	 * @param minutaCon the minutaCon to set
	 */
	public void setMinutaCon(Short minutaCon) {
		this.minutaCon = minutaCon;
	}

	/**
	 * @return the flujoId
	 */
	public Short getFlujoId() {
		return flujoId;
	}

	/**
	 * @param flujoId the flujoId to set
	 */
	public void setFlujoId(Short flujoId) {
		this.flujoId = flujoId;
	}

	/**
	 * @return the minutaCrea
	 */
	public String getMinutaCrea() {
		return minutaCrea;
	}

	/**
	 * @param minutaCrea the minutaCrea to set
	 */
	public void setMinutaCrea(String minutaCrea) {
		this.minutaCrea = minutaCrea;
	}

	/**
	 * @return the minutaNomb
	 */
	public String getMinutaNomb() {
		return minutaNomb;
	}

	/**
	 * @param minutaNomb the minutaNomb to set
	 */
	public void setMinutaNomb(String minutaNomb) {
		this.minutaNomb = minutaNomb;
	}

	/**
	 * @return the minutaDurac
	 */
	public Integer getMinutaDurac() {
		return minutaDurac;
	}

	/**
	 * @param minutaDurac the minutaDurac to set
	 */
	public void setMinutaDurac(Integer minutaDurac) {
		this.minutaDurac = minutaDurac;
	}

	/**
	 * @return the minutaFecha
	 */
	public Date getMinutaFecha() {
		return minutaFecha;
	}

	/**
	 * @param minutaFecha the minutaFecha to set
	 */
	public void setMinutaFecha(Date minutaFecha) {
		this.minutaFecha = minutaFecha;
	}

	/**
	 * @return the minutaFechLong
	 */
	public Long getMinutaFechLong() {
		return minutaFechLong;
	}

	/**
	 * @param minutaFechLong the minutaFechLong to set
	 */
	public void setMinutaFechLong(Long minutaFechLong) {
		this.minutaFechLong = minutaFechLong;
	}

	/**
	 * @return the minutaCreaLong
	 */
	public Long getMinutaCreaLong() {
		return minutaCreaLong;
	}

	/**
	 * @param minutaCreaLong the minutaCreaLong to set
	 */
	public void setMinutaCreaLong(Long minutaCreaLong) {
		this.minutaCreaLong = minutaCreaLong;
	}

	/**
	 * @return the minutaIni
	 */
	public Time getMinutaIni() {
		return minutaIni;
	}

	/**
	 * @param minutaIni the minutaIni to set
	 */
	public void setMinutaIni(Time minutaIni) {
		this.minutaIni = minutaIni;
	}

	/**
	 * @return the minutaFin
	 */
	public Time getMinutaFin() {
		return minutaFin;
	}

	/**
	 * @param minutaFin the minutaFin to set
	 */
	public void setMinutaFin(Time minutaFin) {
		this.minutaFin = minutaFin;
	}

	/**
	 * @return the minutaObs
	 */
	public String getMinutaObs() {
		return minutaObs;
	}

	/**
	 * @param minutaObs the minutaObs to set
	 */
	public void setMinutaObs(String minutaObs) {
		this.minutaObs = minutaObs;
	}

	/**
	 * @return the minutaObj
	 */
	public String getMinutaObj() {
		return minutaObj;
	}

	/**
	 * @param minutaObj the minutaObj to set
	 */
	public void setMinutaObj(String minutaObj) {
		this.minutaObj = minutaObj;
	}

	/**
	 * @return the minutaAct
	 */
	public Boolean getMinutaAct() {
		return minutaAct;
	}

	/**
	 * @param minutaAct the minutaAct to set
	 */
	public void setMinutaAct(Boolean minutaAct) {
		this.minutaAct = minutaAct;
	}

	/**
	 * @return the empleado
	 */
	public Empleado getEmpleado() {
		return empleado;
	}

	/**
	 * @param empleado the empleado to set
	 */
	public void setEmpleado(Empleado empleado) {
		this.empleado = empleado;
	}

	/**
	 * @return the proyecto
	 */
	public Proyecto getProyecto() {
		return proyecto;
	}

	/**
	 * @param proyecto the proyecto to set
	 */
	public void setProyecto(Proyecto proyecto) {
		this.proyecto = proyecto;
	}

}
