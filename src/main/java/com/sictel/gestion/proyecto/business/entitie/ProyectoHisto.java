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
@Table(name = "proyecto_histo")
public class ProyectoHisto {

	@Id
	@Column(name = "`proyectoHistoId`")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long proyectoHistoId;

	@Column(name = "`proyectoId`")
	private UUID proyectoId;

	@Column(name = "`proyectoHistoFecha`", columnDefinition = "DATE")
	private Date proyectoHistoFecha;

	@Column(name = "`proyectoHistoFechaLong`")
	private Long proyectoHistoFechaLong;

	@Column(name = "`proyectoHistoStatus`")
	private String proyectoHistoStatus;

	@Column(name = "`proyectoHistoIni`", columnDefinition = "DATE")
	private Date proyectoHistoIni;

	@Column(name = "`proyectoHistoFin`", columnDefinition = "DATE")
	private Date proyectoHistoFin;

	@Column(name = "`proyectoHistoObjet`")
	private String proyectoHistoObjet;

	@Column(name = "`proyectoHistoAlcan`")
	private String proyectoHistoAlcan;

	@Column(name = "`proyectoHistoBenef`")
	private String proyectoHistoBenef;

	@Column(name = "`proyectoHistoCrea`")
	private String proyectoHistoCrea;

	@Column(name = "`proyectoHistoAct`")
	private Boolean proyectoHistoAct;

	@JoinColumn(name = "`proyectoHistoCrea`", insertable = false, updatable = false)
	@OneToOne(fetch = FetchType.EAGER)
	private Empleado empleado;

	@JoinColumn(name = "`proyectoId`", insertable = false, updatable = false)
	@OneToOne(fetch = FetchType.EAGER)
	private Proyecto proyecto;

	@OneToMany(fetch = FetchType.EAGER)
	@JoinColumn(name = "`proyectoHistoId`", referencedColumnName = "`proyectoHistoId`", insertable = false, updatable = false)
	List<Participante> participantes;

	/**
	 * @return the proyectoHistoId
	 */
	public Long getProyectoHistoId() {
		return proyectoHistoId;
	}

	/**
	 * @param proyectoHistoId the proyectoHistoId to set
	 */
	public void setProyectoHistoId(Long proyectoHistoId) {
		this.proyectoHistoId = proyectoHistoId;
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
	 * @return the proyectoHistoFecha
	 */
	public Date getProyectoHistoFecha() {
		return proyectoHistoFecha;
	}

	/**
	 * @param proyectoHistoFecha the proyectoHistoFecha to set
	 */
	public void setProyectoHistoFecha(Date proyectoHistoFecha) {
		this.proyectoHistoFecha = proyectoHistoFecha;
	}

	/**
	 * @return the proyectoHistoFechaLong
	 */
	public Long getProyectoHistoFechaLong() {
		return proyectoHistoFechaLong;
	}

	/**
	 * @param proyectoHistoFechaLong the proyectoHistoFechaLong to set
	 */
	public void setProyectoHistoFechaLong(Long proyectoHistoFechaLong) {
		this.proyectoHistoFechaLong = proyectoHistoFechaLong;
	}

	/**
	 * @return the proyectoHistoStatus
	 */
	public String getProyectoHistoStatus() {
		return proyectoHistoStatus;
	}

	/**
	 * @param proyectoHistoStatus the proyectoHistoStatus to set
	 */
	public void setProyectoHistoStatus(String proyectoHistoStatus) {
		this.proyectoHistoStatus = proyectoHistoStatus;
	}

	/**
	 * @return the proyectoHistoIni
	 */
	public Date getProyectoHistoIni() {
		return proyectoHistoIni;
	}

	/**
	 * @param proyectoHistoIni the proyectoHistoIni to set
	 */
	public void setProyectoHistoIni(Date proyectoHistoIni) {
		this.proyectoHistoIni = proyectoHistoIni;
	}

	/**
	 * @return the proyectoHistoFin
	 */
	public Date getProyectoHistoFin() {
		return proyectoHistoFin;
	}

	/**
	 * @param proyectoHistoFin the proyectoHistoFin to set
	 */
	public void setProyectoHistoFin(Date proyectoHistoFin) {
		this.proyectoHistoFin = proyectoHistoFin;
	}

	/**
	 * @return the proyectoHistoObjet
	 */
	public String getProyectoHistoObjet() {
		return proyectoHistoObjet;
	}

	/**
	 * @param proyectoHistoObjet the proyectoHistoObjet to set
	 */
	public void setProyectoHistoObjet(String proyectoHistoObjet) {
		this.proyectoHistoObjet = proyectoHistoObjet;
	}

	/**
	 * @return the proyectoHistoAlcan
	 */
	public String getProyectoHistoAlcan() {
		return proyectoHistoAlcan;
	}

	/**
	 * @param proyectoHistoAlcan the proyectoHistoAlcan to set
	 */
	public void setProyectoHistoAlcan(String proyectoHistoAlcan) {
		this.proyectoHistoAlcan = proyectoHistoAlcan;
	}

	/**
	 * @return the proyectoHistoBenef
	 */
	public String getProyectoHistoBenef() {
		return proyectoHistoBenef;
	}

	/**
	 * @param proyectoHistoBenef the proyectoHistoBenef to set
	 */
	public void setProyectoHistoBenef(String proyectoHistoBenef) {
		this.proyectoHistoBenef = proyectoHistoBenef;
	}

	/**
	 * @return the proyectoHistoCrea
	 */
	public String getProyectoHistoCrea() {
		return proyectoHistoCrea;
	}

	/**
	 * @param proyectoHistoCrea the proyectoHistoCrea to set
	 */
	public void setProyectoHistoCrea(String proyectoHistoCrea) {
		this.proyectoHistoCrea = proyectoHistoCrea;
	}

	/**
	 * @return the proyectoHistoAct
	 */
	public Boolean getProyectoHistoAct() {
		return proyectoHistoAct;
	}

	/**
	 * @param proyectoHistoAct the proyectoHistoAct to set
	 */
	public void setProyectoHistoAct(Boolean proyectoHistoAct) {
		this.proyectoHistoAct = proyectoHistoAct;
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

	/**
	 * @return the participantes
	 */
	public List<Participante> getParticipantes() {
		return participantes;
	}

	/**
	 * @param participantes the participantes to set
	 */
	public void setParticipantes(List<Participante> participantes) {
		this.participantes = participantes;
	}

}
