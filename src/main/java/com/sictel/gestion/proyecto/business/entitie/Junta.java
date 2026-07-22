/**
 * 
 */
package com.sictel.gestion.proyecto.business.entitie;

import java.sql.Time;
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
@Table(name = "junta")
public class Junta {

	@Id
	@Column(name = "`juntaId`")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long juntaId;

	@Column(name = "`proyectoId`")
	private UUID proyectoId;

	@Column(name = "`minutaId`")
	private Long minutaId;

	@Column(name = "`juntaCrea`")
	private String juntaCrea;

	@Column(name = "`juntaCon`")
	private Short juntaCon;

	@Column(name = "`flujoId`")
	private Short flujoId;

	@Column(name = "`juntaNomb`")
	private String juntaNomb;

	@Column(name = "`juntaDurac`")
	private Integer juntaDurac;

	@Column(name = "`juntaFecha`", columnDefinition = "DATE")
	private Date juntaFecha;

	@Column(name = "`juntaFechLong`")
	private Long juntaFechLong;

	@Column(name = "`juntaCreaLong`")
	private Long juntaCreaLong;

	@Column(name = "`juntaIni`", columnDefinition = "TIME")
	private Time juntaIni;

	@Column(name = "`juntaFin`", columnDefinition = "TIME")
	private Time juntaFin;

	@Column(name = "`juntaMeetingId`")
	private String juntaMeetingId;

	@Column(name = "`juntaObje`")
	private String juntaObje;

	@Column(name = "`juntaStatus`")
	private String juntaStatus;

	@Column(name = "`juntaAct`")
	private Boolean juntaAct;

	@JoinColumn(name = "`juntaCrea`", insertable = false, updatable = false)
	@OneToOne(fetch = FetchType.EAGER)
	private Empleado empleado;

	@OneToMany(fetch = FetchType.EAGER)
	@JoinColumn(name = "`juntaId`", referencedColumnName = "`juntaId`", insertable = false, updatable = false)
	List<JuntaActivi> juntaActivis;

	@JoinColumn(name = "`proyectoId`", insertable = false, updatable = false)
	@OneToOne(fetch = FetchType.EAGER)
	private Proyecto proyecto;

	@JoinColumn(name = "`minutaId`", insertable = false, updatable = false)
	@OneToOne(fetch = FetchType.EAGER)
	private Minuta minuta;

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
	 * @return the juntaCrea
	 */
	public String getJuntaCrea() {
		return juntaCrea;
	}

	/**
	 * @param juntaCrea the juntaCrea to set
	 */
	public void setJuntaCrea(String juntaCrea) {
		this.juntaCrea = juntaCrea;
	}

	/**
	 * @return the juntaCon
	 */
	public Short getJuntaCon() {
		return juntaCon;
	}

	/**
	 * @param juntaCon the juntaCon to set
	 */
	public void setJuntaCon(Short juntaCon) {
		this.juntaCon = juntaCon;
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
	 * @return the juntaNomb
	 */
	public String getJuntaNomb() {
		return juntaNomb;
	}

	/**
	 * @param juntaNomb the juntaNomb to set
	 */
	public void setJuntaNomb(String juntaNomb) {
		this.juntaNomb = juntaNomb;
	}

	/**
	 * @return the juntaDurac
	 */
	public Integer getJuntaDurac() {
		return juntaDurac;
	}

	/**
	 * @param juntaDurac the juntaDurac to set
	 */
	public void setJuntaDurac(Integer juntaDurac) {
		this.juntaDurac = juntaDurac;
	}

	/**
	 * @return the juntaFecha
	 */
	public Date getJuntaFecha() {
		return juntaFecha;
	}

	/**
	 * @param juntaFecha the juntaFecha to set
	 */
	public void setJuntaFecha(Date juntaFecha) {
		this.juntaFecha = juntaFecha;
	}

	/**
	 * @return the juntaFechLong
	 */
	public Long getJuntaFechLong() {
		return juntaFechLong;
	}

	/**
	 * @param juntaFechLong the juntaFechLong to set
	 */
	public void setJuntaFechLong(Long juntaFechLong) {
		this.juntaFechLong = juntaFechLong;
	}

	/**
	 * @return the juntaCreaLong
	 */
	public Long getJuntaCreaLong() {
		return juntaCreaLong;
	}

	/**
	 * @param juntaCreaLong the juntaCreaLong to set
	 */
	public void setJuntaCreaLong(Long juntaCreaLong) {
		this.juntaCreaLong = juntaCreaLong;
	}

	/**
	 * @return the juntaIni
	 */
	public Time getJuntaIni() {
		return juntaIni;
	}

	/**
	 * @param juntaIni the juntaIni to set
	 */
	public void setJuntaIni(Time juntaIni) {
		this.juntaIni = juntaIni;
	}

	/**
	 * @return the juntaFin
	 */
	public Time getJuntaFin() {
		return juntaFin;
	}

	/**
	 * @param juntaFin the juntaFin to set
	 */
	public void setJuntaFin(Time juntaFin) {
		this.juntaFin = juntaFin;
	}

	/**
	 * @return the juntaMeetingId
	 */
	public String getJuntaMeetingId() {
		return juntaMeetingId;
	}

	/**
	 * @param juntaMeetingId the juntaMeetingId to set
	 */
	public void setJuntaMeetingId(String juntaMeetingId) {
		this.juntaMeetingId = juntaMeetingId;
	}

	/**
	 * @return the juntaObje
	 */
	public String getJuntaObje() {
		return juntaObje;
	}

	/**
	 * @param juntaObje the juntaObje to set
	 */
	public void setJuntaObje(String juntaObje) {
		this.juntaObje = juntaObje;
	}

	/**
	 * @return the juntaStatus
	 */
	public String getJuntaStatus() {
		return juntaStatus;
	}

	/**
	 * @param juntaStatus the juntaStatus to set
	 */
	public void setJuntaStatus(String juntaStatus) {
		this.juntaStatus = juntaStatus;
	}

	/**
	 * @return the juntaAct
	 */
	public Boolean getJuntaAct() {
		return juntaAct;
	}

	/**
	 * @param juntaAct the juntaAct to set
	 */
	public void setJuntaAct(Boolean juntaAct) {
		this.juntaAct = juntaAct;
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
	 * @return the juntaActivis
	 */
	public List<JuntaActivi> getJuntaActivis() {
		return juntaActivis;
	}

	/**
	 * @param juntaActivis the juntaActivis to set
	 */
	public void setJuntaActivis(List<JuntaActivi> juntaActivis) {
		this.juntaActivis = juntaActivis;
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

	/**
	 * @return the minuta
	 */
	public Minuta getMinuta() {
		return minuta;
	}

	/**
	 * @param minuta the minuta to set
	 */
	public void setMinuta(Minuta minuta) {
		this.minuta = minuta;
	}

}
