/**
 * 
 */
package com.sictel.gestion.proyecto.business.dto;

import java.io.InputStream;

import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

/**
 * 
 */
public class ProyectoResumen {

	private String proyectoFecha;
	private String proyectoObjet;
	private String proyectoIden;
	private String proyectoAlcan;
	private String proyectoBenef;
	private String proyectoNomb;
	private String proyectoResp;
	private String proyectoIni;
	private String proyectoFin;
	private String proyectoUrl;
	private InputStream imgLo;
	private InputStream imgQr;
	private JRBeanCollectionDataSource empleados;

	/**
	 * @return the proyectoFecha
	 */
	public String getProyectoFecha() {
		return proyectoFecha;
	}

	/**
	 * @param proyectoFecha the proyectoFecha to set
	 */
	public void setProyectoFecha(String proyectoFecha) {
		this.proyectoFecha = proyectoFecha;
	}

	/**
	 * @return the proyectoObjet
	 */
	public String getProyectoObjet() {
		return proyectoObjet;
	}

	/**
	 * @param proyectoObjet the proyectoObjet to set
	 */
	public void setProyectoObjet(String proyectoObjet) {
		this.proyectoObjet = proyectoObjet;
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
	 * @return the proyectoAlcan
	 */
	public String getProyectoAlcan() {
		return proyectoAlcan;
	}

	/**
	 * @param proyectoAlcan the proyectoAlcan to set
	 */
	public void setProyectoAlcan(String proyectoAlcan) {
		this.proyectoAlcan = proyectoAlcan;
	}

	/**
	 * @return the proyectoBenef
	 */
	public String getProyectoBenef() {
		return proyectoBenef;
	}

	/**
	 * @param proyectoBenef the proyectoBenef to set
	 */
	public void setProyectoBenef(String proyectoBenef) {
		this.proyectoBenef = proyectoBenef;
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
	 * @return the proyectoIni
	 */
	public String getProyectoIni() {
		return proyectoIni;
	}

	/**
	 * @param proyectoIni the proyectoIni to set
	 */
	public void setProyectoIni(String proyectoIni) {
		this.proyectoIni = proyectoIni;
	}

	/**
	 * @return the proyectoFin
	 */
	public String getProyectoFin() {
		return proyectoFin;
	}

	/**
	 * @param proyectoFin the proyectoFin to set
	 */
	public void setProyectoFin(String proyectoFin) {
		this.proyectoFin = proyectoFin;
	}

	/**
	 * @return the proyectoUrl
	 */
	public String getProyectoUrl() {
		return proyectoUrl;
	}

	/**
	 * @param proyectoUrl the proyectoUrl to set
	 */
	public void setProyectoUrl(String proyectoUrl) {
		this.proyectoUrl = proyectoUrl;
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
	 * @return the imgQr
	 */
	public InputStream getImgQr() {
		return imgQr;
	}

	/**
	 * @param imgQr the imgQr to set
	 */
	public void setImgQr(InputStream imgQr) {
		this.imgQr = imgQr;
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

}
