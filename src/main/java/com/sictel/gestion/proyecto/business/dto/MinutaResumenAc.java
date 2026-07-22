/**
 * 
 */
package com.sictel.gestion.proyecto.business.dto;

import java.util.Comparator;

/**
 * 
 */
public class MinutaResumenAc  implements Comparator<MinutaResumenAc>{

	private String no;
	private String actividad;
	private String compromiso;
	private String acTxt;
	private String responsable;
	private String fecha;

	/**
	 * @return the no
	 */
	public String getNo() {
		return no;
	}

	/**
	 * @param no the no to set
	 */
	public void setNo(String no) {
		this.no = no;
	}

	/**
	 * @return the actividad
	 */
	public String getActividad() {
		return actividad;
	}

	/**
	 * @param actividad the actividad to set
	 */
	public void setActividad(String actividad) {
		this.actividad = actividad;
	}

	/**
	 * @return the compromiso
	 */
	public String getCompromiso() {
		return compromiso;
	}

	/**
	 * @param compromiso the compromiso to set
	 */
	public void setCompromiso(String compromiso) {
		this.compromiso = compromiso;
	}

	/**
	 * @return the acTxt
	 */
	public String getAcTxt() {
		return acTxt;
	}

	/**
	 * @param acTxt the acTxt to set
	 */
	public void setAcTxt(String acTxt) {
		this.acTxt = acTxt;
	}

	/**
	 * @return the responsable
	 */
	public String getResponsable() {
		return responsable;
	}

	/**
	 * @param responsable the responsable to set
	 */
	public void setResponsable(String responsable) {
		this.responsable = responsable;
	}

	/**
	 * @return the fecha
	 */
	public String getFecha() {
		return fecha;
	}

	/**
	 * @param fecha the fecha to set
	 */
	public void setFecha(String fecha) {
		this.fecha = fecha;
	}

	@Override
	public int compare(MinutaResumenAc o1, MinutaResumenAc o2) {
		return o1.getNo().compareTo(o2.getNo());
	}

}
