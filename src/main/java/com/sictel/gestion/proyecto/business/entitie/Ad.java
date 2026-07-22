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
@Table(name = "ad")
public class Ad {

	@Id
	@Column(name = "`adId`")
	private String adId;

	@Column(name = "`adNomb`")
	private String adNomb;

	@Column(name = "`adPuesto`")
	private String adPuesto;

	@Column(name = "`adEmail`")
	private String adEmail;

	@Column(name = "`adTel`")
	private String adTel;

	@Column(name = "`adAct`")
	private Boolean adAct;

	/**
	 * @return the adId
	 */
	public String getAdId() {
		return adId;
	}

	/**
	 * @param adId the adId to set
	 */
	public void setAdId(String adId) {
		this.adId = adId;
	}

	/**
	 * @return the adNomb
	 */
	public String getAdNomb() {
		return adNomb;
	}

	/**
	 * @param adNomb the adNomb to set
	 */
	public void setAdNomb(String adNomb) {
		this.adNomb = adNomb;
	}

	/**
	 * @return the adPuesto
	 */
	public String getAdPuesto() {
		return adPuesto;
	}

	/**
	 * @param adPuesto the adPuesto to set
	 */
	public void setAdPuesto(String adPuesto) {
		this.adPuesto = adPuesto;
	}

	/**
	 * @return the adEmail
	 */
	public String getAdEmail() {
		return adEmail;
	}

	/**
	 * @param adEmail the adEmail to set
	 */
	public void setAdEmail(String adEmail) {
		this.adEmail = adEmail;
	}

	/**
	 * @return the adTel
	 */
	public String getAdTel() {
		return adTel;
	}

	/**
	 * @param adTel the adTel to set
	 */
	public void setAdTel(String adTel) {
		this.adTel = adTel;
	}

	/**
	 * @return the adAct
	 */
	public Boolean getAdAct() {
		return adAct;
	}

	/**
	 * @param adAct the adAct to set
	 */
	public void setAdAct(Boolean adAct) {
		this.adAct = adAct;
	}

}
