/**
 * 
 */
package com.sictel.gestion.proyecto.business.dto;

import java.io.InputStream;

import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

/**
 * 
 */
public class MinutaResumen {

	private String minutaFecha;
	private String juntaFecha;
	private String minutaIni;
	private String minutaFin;
	private String minutaObj;
	private String minutaObs;
	private String minutaUrl;
	private InputStream imgLo;
	private JRBeanCollectionDataSource empleados;
	private JRBeanCollectionDataSource actividades;
	private JRBeanCollectionDataSource puntos;
	private JRBeanCollectionDataSource acs;

	/**
	 * @return the minutaFecha
	 */
	public String getMinutaFecha() {
		return minutaFecha;
	}

	/**
	 * @param minutaFecha the minutaFecha to set
	 */
	public void setMinutaFecha(String minutaFecha) {
		this.minutaFecha = minutaFecha;
	}

	/**
	 * @return the juntaFecha
	 */
	public String getJuntaFecha() {
		return juntaFecha;
	}

	/**
	 * @param juntaFecha the juntaFecha to set
	 */
	public void setJuntaFecha(String juntaFecha) {
		this.juntaFecha = juntaFecha;
	}

	/**
	 * @return the minutaIni
	 */
	public String getMinutaIni() {
		return minutaIni;
	}

	/**
	 * @param minutaIni the minutaIni to set
	 */
	public void setMinutaIni(String minutaIni) {
		this.minutaIni = minutaIni;
	}

	/**
	 * @return the minutaFin
	 */
	public String getMinutaFin() {
		return minutaFin;
	}

	/**
	 * @param minutaFin the minutaFin to set
	 */
	public void setMinutaFin(String minutaFin) {
		this.minutaFin = minutaFin;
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
	 * @return the minutaUrl
	 */
	public String getMinutaUrl() {
		return minutaUrl;
	}

	/**
	 * @param minutaUrl the minutaUrl to set
	 */
	public void setMinutaUrl(String minutaUrl) {
		this.minutaUrl = minutaUrl;
	}

	/**
	 * @return the imgLo
	 */
	public InputStream getImgLo() {
		return imgLo;
	}

	/**
	 * @param imgLo the imgLo to set
	 */
	public void setImgLo(InputStream imgLo) {
		this.imgLo = imgLo;
	}

	/**
	 * @return the empleados
	 */
	public JRBeanCollectionDataSource getEmpleados() {
		return empleados;
	}

	/**
	 * @param empleados the empleados to set
	 */
	public void setEmpleados(JRBeanCollectionDataSource empleados) {
		this.empleados = empleados;
	}

	/**
	 * @return the actividades
	 */
	public JRBeanCollectionDataSource getActividades() {
		return actividades;
	}

	/**
	 * @param actividades the actividades to set
	 */
	public void setActividades(JRBeanCollectionDataSource actividades) {
		this.actividades = actividades;
	}

	/**
	 * @return the puntos
	 */
	public JRBeanCollectionDataSource getPuntos() {
		return puntos;
	}

	/**
	 * @param puntos the puntos to set
	 */
	public void setPuntos(JRBeanCollectionDataSource puntos) {
		this.puntos = puntos;
	}

	/**
	 * @return the acs
	 */
	public JRBeanCollectionDataSource getAcs() {
		return acs;
	}

	/**
	 * @param acs the acs to set
	 */
	public void setAcs(JRBeanCollectionDataSource acs) {
		this.acs = acs;
	}

}
