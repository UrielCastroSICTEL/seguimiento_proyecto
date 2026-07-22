/**
 * 
 */
package com.sictel.gestion.proyecto.business.entitie;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * @author Uriel Castro ucastro@sictel.com
 *
 */
@Entity
@Table(name = "responsable")
public class Responsable {

	@Id
	@Column(name = "`responsableId`")
	private String responsableId;

	@Column(name = "`rolId`")
	private String rolId;

	@Column(name = "`responsableNomCompl`")
	private String responsableNomCompl;

	@Column(name = "`responsableEmail`")
	private String responsableEmail;

	@Column(name = "`responsableTel`")
	private String responsableTel;

	@Column(name = "`responsableAct`")
	private Boolean responsableAct;

	/**
	 * @return the responsableId
	 */
	public String getResponsableId() {
		return responsableId;
	}

	/**
	 * @param responsableId the responsableId to set
	 */
	public void setResponsableId(String responsableId) {
		this.responsableId = responsableId;
	}

	/**
	 * @return the rolId
	 */
	public String getRolId() {
		return rolId;
	}

	/**
	 * @param rolId the rolId to set
	 */
	public void setRolId(String rolId) {
		this.rolId = rolId;
	}

	/**
	 * @return the responsableNomCompl
	 */
	public String getResponsableNomCompl() {
		return responsableNomCompl;
	}

	/**
	 * @param responsableNomCompl the responsableNomCompl to set
	 */
	public void setResponsableNomCompl(String responsableNomCompl) {
		this.responsableNomCompl = responsableNomCompl;
	}

	/**
	 * @return the responsableEmail
	 */
	public String getResponsableEmail() {
		return responsableEmail;
	}

	/**
	 * @param responsableEmail the responsableEmail to set
	 */
	public void setResponsableEmail(String responsableEmail) {
		this.responsableEmail = responsableEmail;
	}

	/**
	 * @return the responsableTel
	 */
	public String getResponsableTel() {
		return responsableTel;
	}

	/**
	 * @param responsableTel the responsableTel to set
	 */
	public void setResponsableTel(String responsableTel) {
		this.responsableTel = responsableTel;
	}

	/**
	 * @return the responsableAct
	 */
	public Boolean getResponsableAct() {
		return responsableAct;
	}

	/**
	 * @param responsableAct the responsableAct to set
	 */
	public void setResponsableAct(Boolean responsableAct) {
		this.responsableAct = responsableAct;
	}

}
