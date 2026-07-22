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
@Table(name = "participante")
public class Participante {

	@EmbeddedId
	private ParticipanteId participanteId;

	@Column(name = "`participanteCargo`")
	private String participanteCargo;

	@Column(name = "`participanteAgr`")
	private String participanteAgr;

	@Column(name = "`participanteAct`")
	private Boolean participanteAct;

	@JoinColumn(name = "`empleadoId`", insertable = false, updatable = false)
	@OneToOne(fetch = FetchType.EAGER)
	private Empleado empleado;

	public Participante() {
		super();
	}

	/**
	 * @param participanteId
	 * @param participanteCargo
	 * @param participanteAgr
	 * @param participanteAct
	 * @param empleado
	 */
	public Participante(ParticipanteId participanteId, String participanteCargo, String participanteAgr,
			Boolean participanteAct) {
		super();
		this.participanteId = participanteId;
		this.participanteCargo = participanteCargo;
		this.participanteAgr = participanteAgr;
		this.participanteAct = participanteAct;
	}

	/**
	 * @return the participanteId
	 */
	public ParticipanteId getParticipanteId() {
		return participanteId;
	}

	/**
	 * @param participanteId the participanteId to set
	 */
	public void setParticipanteId(ParticipanteId participanteId) {
		this.participanteId = participanteId;
	}

	/**
	 * @return the participanteCargo
	 */
	public String getParticipanteCargo() {
		return participanteCargo;
	}

	/**
	 * @param participanteCargo the participanteCargo to set
	 */
	public void setParticipanteCargo(String participanteCargo) {
		this.participanteCargo = participanteCargo;
	}

	/**
	 * @return the participanteAgr
	 */
	public String getParticipanteAgr() {
		return participanteAgr;
	}

	/**
	 * @param participanteAgr the participanteAgr to set
	 */
	public void setParticipanteAgr(String participanteAgr) {
		this.participanteAgr = participanteAgr;
	}

	/**
	 * @return the participanteAct
	 */
	public Boolean getParticipanteAct() {
		return participanteAct;
	}

	/**
	 * @param participanteAct the participanteAct to set
	 */
	public void setParticipanteAct(Boolean participanteAct) {
		this.participanteAct = participanteAct;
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
