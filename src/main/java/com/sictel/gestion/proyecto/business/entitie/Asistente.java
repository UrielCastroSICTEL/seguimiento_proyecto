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
@Table(name = "asistente")
public class Asistente {

	@EmbeddedId
	private AsistenteId asistenteId;

	@Column(name = "`asistenteAgr`")
	private String asistenteAgr;

	@Column(name = "`asistenteCargo`")
	private String asistenteCargo;

	@Column(name = "`asistentePre`")
	private Boolean asistentePre;

	@Column(name = "`asistenteAct`")
	private Boolean asistenteAct;

	@JoinColumn(name = "`empleadoId`", insertable = false, updatable = false)
	@OneToOne(fetch = FetchType.EAGER)
	private Empleado empleado;

	public Asistente() {
		super();
	}

	/**
	 * @param asistenteId
	 * @param asistenteAgr
	 * @param asistenteCargo
	 * @param asistentePre
	 * @param asistenteAct
	 */
	public Asistente(AsistenteId asistenteId, String asistenteAgr, String asistenteCargo, Boolean asistentePre,
			Boolean asistenteAct) {
		super();
		this.asistenteId = asistenteId;
		this.asistenteAgr = asistenteAgr;
		this.asistenteCargo = asistenteCargo;
		this.asistentePre = asistentePre;
		this.asistenteAct = asistenteAct;
	}

	/**
	 * @return the asistenteId
	 */
	public AsistenteId getAsistenteId() {
		return asistenteId;
	}

	/**
	 * @param asistenteId the asistenteId to set
	 */
	public void setAsistenteId(AsistenteId asistenteId) {
		this.asistenteId = asistenteId;
	}

	/**
	 * @return the asistenteAgr
	 */
	public String getAsistenteAgr() {
		return asistenteAgr;
	}

	/**
	 * @param asistenteAgr the asistenteAgr to set
	 */
	public void setAsistenteAgr(String asistenteAgr) {
		this.asistenteAgr = asistenteAgr;
	}

	/**
	 * @return the asistenteCargo
	 */
	public String getAsistenteCargo() {
		return asistenteCargo;
	}

	/**
	 * @param asistenteCargo the asistenteCargo to set
	 */
	public void setAsistenteCargo(String asistenteCargo) {
		this.asistenteCargo = asistenteCargo;
	}

	/**
	 * @return the asistentePre
	 */
	public Boolean getAsistentePre() {
		return asistentePre;
	}

	/**
	 * @param asistentePre the asistentePre to set
	 */
	public void setAsistentePre(Boolean asistentePre) {
		this.asistentePre = asistentePre;
	}

	/**
	 * @return the asistenteAct
	 */
	public Boolean getAsistenteAct() {
		return asistenteAct;
	}

	/**
	 * @param asistenteAct the asistenteAct to set
	 */
	public void setAsistenteAct(Boolean asistenteAct) {
		this.asistenteAct = asistenteAct;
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

}
