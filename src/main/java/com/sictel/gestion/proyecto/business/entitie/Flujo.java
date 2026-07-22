/**
 * 
 */
package com.sictel.gestion.proyecto.business.entitie;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

/**
 * @author Uriel Castro ucastro@sictel.com
 *
 */
@Entity
@Table(name = "flujo")
public class Flujo {

	@Id
	@Column(name = "`flujoId`")
	private Short flujoId;

	@Column(name = "`flujoTipo`")
	private String flujoTipo;

	@Column(name = "`proyectoTipo`")
	private String proyectoTipo;

	@Column(name = "`flujoNivel`")
	private Short flujoNivel;

	@Column(name = "`flujoOrd`")
	private Short flujoOrd;

	@Column(name = "`flujoSla`")
	private Short flujoSla;

	@Column(name = "`flujoSub`")
	private Short flujoSub;

	@Column(name = "`flujoNomb`")
	private String flujoNomb;

	@Column(name = "`flujoEvadir`")
	private Boolean flujoEvadir;

	@Column(name = "`flujoAct`")
	private Boolean flujoAct;

	@JoinColumn(name = "`flujoSub`", insertable = false, updatable = false)
	@OneToOne(fetch = FetchType.EAGER)
	private Flujo flujo;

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
	 * @return the flujoTipo
	 */
	public String getFlujoTipo() {
		return flujoTipo;
	}

	/**
	 * @param flujoTipo the flujoTipo to set
	 */
	public void setFlujoTipo(String flujoTipo) {
		this.flujoTipo = flujoTipo;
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
	 * @return the flujoNivel
	 */
	public Short getFlujoNivel() {
		return flujoNivel;
	}

	/**
	 * @param flujoNivel the flujoNivel to set
	 */
	public void setFlujoNivel(Short flujoNivel) {
		this.flujoNivel = flujoNivel;
	}

	/**
	 * @return the flujoOrd
	 */
	public Short getFlujoOrd() {
		return flujoOrd;
	}

	/**
	 * @param flujoOrd the flujoOrd to set
	 */
	public void setFlujoOrd(Short flujoOrd) {
		this.flujoOrd = flujoOrd;
	}

	/**
	 * @return the flujoSla
	 */
	public Short getFlujoSla() {
		return flujoSla;
	}

	/**
	 * @param flujoSla the flujoSla to set
	 */
	public void setFlujoSla(Short flujoSla) {
		this.flujoSla = flujoSla;
	}

	/**
	 * @return the flujoSub
	 */
	public Short getFlujoSub() {
		return flujoSub;
	}

	/**
	 * @param flujoSub the flujoSub to set
	 */
	public void setFlujoSub(Short flujoSub) {
		this.flujoSub = flujoSub;
	}

	/**
	 * @return the flujoNomb
	 */
	public String getFlujoNomb() {
		return flujoNomb;
	}

	/**
	 * @param flujoNomb the flujoNomb to set
	 */
	public void setFlujoNomb(String flujoNomb) {
		this.flujoNomb = flujoNomb;
	}

	/**
	 * @return the flujoEvadir
	 */
	public Boolean getFlujoEvadir() {
		return flujoEvadir;
	}

	/**
	 * @param flujoEvadir the flujoEvadir to set
	 */
	public void setFlujoEvadir(Boolean flujoEvadir) {
		this.flujoEvadir = flujoEvadir;
	}

	/**
	 * @return the flujoAct
	 */
	public Boolean getFlujoAct() {
		return flujoAct;
	}

	/**
	 * @param flujoAct the flujoAct to set
	 */
	public void setFlujoAct(Boolean flujoAct) {
		this.flujoAct = flujoAct;
	}

	/**
	 * @return the flujo
	 */
	public Flujo getFlujo() {
		return flujo;
	}

	/**
	 * @param flujo the flujo to set
	 */
	public void setFlujo(Flujo flujo) {
		this.flujo = flujo;
	}

}
