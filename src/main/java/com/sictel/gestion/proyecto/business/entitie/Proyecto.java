/**
 * 
 */
package com.sictel.gestion.proyecto.business.entitie;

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
import jakarta.persistence.Transient;

/**
 * @author Uriel Castro ucastro@sictel.com
 *
 */
@Entity
@Table(name = "proyecto")
public class Proyecto {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "`proyectoId`", columnDefinition = "UUID", updatable = false, nullable = false)
	private UUID proyectoId;

	@Column(name = "`proyectoTipo`")
	private String proyectoTipo;

	@Column(name = "`proyectoGrupoId`")
	private String proyectoGrupoId;

	@Column(name = "`proyectoTeamId`")
	private String proyectoTeamId;

	@Column(name = "`proyectoCanalId`")
	private String proyectoCanalId;

	@Column(name = "`proyectoPlannerId`")
	private String proyectoPlannerId;

	@Column(name = "`proyectoTapId`")
	private String proyectoTapId;

	@Column(name = "`proyectoStatus`")
	private String proyectoStatus;

	@Column(name = "`proyectoIden`")
	private String proyectoIden;

	@Column(name = "`proyectoFecha`", columnDefinition = "DATE")
	private Date proyectoFecha;

	@Column(name = "`proyectoFechaLong`")
	private Long proyectoFechaLong;

	@Column(name = "`proyectoNomb`")
	private String proyectoNomb;

	@Column(name = "`proyectoResp`")
	private String proyectoResp;

	@Column(name = "`proyectoAct`")
	private Boolean proyectoAct;

	@Column(name = "`proyectoMemAdd`")
	private Boolean proyectoMemAdd;

	@Column(name = "`proyectoShareUrl`")
	private String proyectoShareUrl;

	@JoinColumn(name = "`proyectoResp`", insertable = false, updatable = false)
	@OneToOne(fetch = FetchType.EAGER)
	private Empleado empleado;

	@Transient
	private ProyectoHisto proyectoHistoUltimo;

	@Transient
	private Integer pendientes;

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
	 * @return the proyectoTipo
	 */
	public String getProyectoTipo() {
		return proyectoTipo;
	}

	/**
	 * @param proyectoTipo the proyectoTipo to set
	 */
	public void setProyectoTipo(String proyectoTipo) {
		this.proyectoTipo = proyectoTipo;
	}

	/**
	 * @return the proyectoGrupoId
	 */
	public String getProyectoGrupoId() {
		return proyectoGrupoId;
	}

	/**
	 * @param proyectoGrupoId the proyectoGrupoId to set
	 */
	public void setProyectoGrupoId(String proyectoGrupoId) {
		this.proyectoGrupoId = proyectoGrupoId;
	}

	/**
	 * @return the proyectoTeamId
	 */
	public String getProyectoTeamId() {
		return proyectoTeamId;
	}

	/**
	 * @param proyectoTeamId the proyectoTeamId to set
	 */
	public void setProyectoTeamId(String proyectoTeamId) {
		this.proyectoTeamId = proyectoTeamId;
	}

	/**
	 * @return the proyectoCanalId
	 */
	public String getProyectoCanalId() {
		return proyectoCanalId;
	}

	/**
	 * @param proyectoCanalId the proyectoCanalId to set
	 */
	public void setProyectoCanalId(String proyectoCanalId) {
		this.proyectoCanalId = proyectoCanalId;
	}

	/**
	 * @return the proyectoPlannerId
	 */
	public String getProyectoPlannerId() {
		return proyectoPlannerId;
	}

	/**
	 * @param proyectoPlannerId the proyectoPlannerId to set
	 */
	public void setProyectoPlannerId(String proyectoPlannerId) {
		this.proyectoPlannerId = proyectoPlannerId;
	}

	/**
	 * @return the proyectoTapId
	 */
	public String getProyectoTapId() {
		return proyectoTapId;
	}

	/**
	 * @param proyectoTapId the proyectoTapId to set
	 */
	public void setProyectoTapId(String proyectoTapId) {
		this.proyectoTapId = proyectoTapId;
	}

	/**
	 * @return the proyectoStatus
	 */
	public String getProyectoStatus() {
		return proyectoStatus;
	}

	/**
	 * @param proyectoStatus the proyectoStatus to set
	 */
	public void setProyectoStatus(String proyectoStatus) {
		this.proyectoStatus = proyectoStatus;
	}

	/**
	 * @return the proyectoIden
	 */
	public String getProyectoIden() {
		return proyectoIden;
	}

	/**
	 * @param proyectoIden the proyectoIden to set
	 */
	public void setProyectoIden(String proyectoIden) {
		this.proyectoIden = proyectoIden;
	}

	/**
	 * @return the proyectoFecha
	 */
	public Date getProyectoFecha() {
		return proyectoFecha;
	}

	/**
	 * @param proyectoFecha the proyectoFecha to set
	 */
	public void setProyectoFecha(Date proyectoFecha) {
		this.proyectoFecha = proyectoFecha;
	}

	/**
	 * @return the proyectoFechaLong
	 */
	public Long getProyectoFechaLong() {
		return proyectoFechaLong;
	}

	/**
	 * @param proyectoFechaLong the proyectoFechaLong to set
	 */
	public void setProyectoFechaLong(Long proyectoFechaLong) {
		this.proyectoFechaLong = proyectoFechaLong;
	}

	/**
	 * @return the proyectoNomb
	 */
	public String getProyectoNomb() {
		return proyectoNomb;
	}

	/**
	 * @param proyectoNomb the proyectoNomb to set
	 */
	public void setProyectoNomb(String proyectoNomb) {
		this.proyectoNomb = proyectoNomb;
	}

	/**
	 * @return the proyectoResp
	 */
	public String getProyectoResp() {
		return proyectoResp;
	}

	/**
	 * @param proyectoResp the proyectoResp to set
	 */
	public void setProyectoResp(String proyectoResp) {
		this.proyectoResp = proyectoResp;
	}

	/**
	 * @return the proyectoAct
	 */
	public Boolean getProyectoAct() {
		return proyectoAct;
	}

	/**
	 * @param proyectoAct the proyectoAct to set
	 */
	public void setProyectoAct(Boolean proyectoAct) {
		this.proyectoAct = proyectoAct;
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
	 * @return the proyectoHistoUltimo
	 */
	public ProyectoHisto getProyectoHistoUltimo() {
		return proyectoHistoUltimo;
	}

	/**
	 * @param proyectoHistoUltimo the proyectoHistoUltimo to set
	 */
	public void setProyectoHistoUltimo(ProyectoHisto proyectoHistoUltimo) {
		this.proyectoHistoUltimo = proyectoHistoUltimo;
	}

	/**
	 * @return the proyectoMemAdd
	 */
	public Boolean getProyectoMemAdd() {
		return proyectoMemAdd;
	}

	/**
	 * @param proyectoMemAdd the proyectoMemAdd to set
	 */
	public void setProyectoMemAdd(Boolean proyectoMemAdd) {
		this.proyectoMemAdd = proyectoMemAdd;
	}

	/**
	 * @return the proyectoShareUrl
	 */
	public String getProyectoShareUrl() {
		return proyectoShareUrl;
	}

	/**
	 * @param proyectoShareUrl the proyectoShareUrl to set
	 */
	public void setProyectoShareUrl(String proyectoShareUrl) {
		this.proyectoShareUrl = proyectoShareUrl;
	}

	/**
	 * @return the pendientes
	 */
	public Integer getPendientes() {
		return pendientes;
	}

	/**
	 * @param pendientes the pendientes to set
	 */
	public void setPendientes(Integer pendientes) {
		this.pendientes = pendientes;
	}

}
