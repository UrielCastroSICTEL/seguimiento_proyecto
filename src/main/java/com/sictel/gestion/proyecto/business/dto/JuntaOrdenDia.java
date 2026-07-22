/**
 * 
 */
package com.sictel.gestion.proyecto.business.dto;

import java.io.InputStream;

import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

/**
 * 
 */
public class JuntaOrdenDia {

	private String proyectoIden;
	private String proyectoFecha;
	private String proyectoNomb;
	private String proyectoResp;

	private String juntaObje;
	private String juntaNomb;
	private String juntaCrea;
	private String juntaFecha;
	private String juntaHorario;
	private String proyectoUrl;
	private InputStream imgLo;
	private InputStream imgQr;
	private JRBeanCollectionDataSource actividades;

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
	 * @return the juntaObje
	 */
	public String getJuntaObje() {
		return juntaObje;
	}

	/**
	 * @param juntaObje the juntaObje to set
	 */
	public void setJuntaObje(String juntaObje) {
		this.juntaObje = juntaObje;
	}

	/**
	 * @return the juntaNomb
	 */
	public String getJuntaNomb() {
		return juntaNomb;
	}

	/**
	 * @param juntaNomb the juntaNomb to set
	 */
	public void setJuntaNomb(String juntaNomb) {
		this.juntaNomb = juntaNomb;
	}

	/**
	 * @return the juntaCrea
	 */
	public String getJuntaCrea() {
		return juntaCrea;
	}

	/**
	 * @param juntaCrea the juntaCrea to set
	 */
	public void setJuntaCrea(String juntaCrea) {
		this.juntaCrea = juntaCrea;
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
	 * @return the juntaHorario
	 */
	public String getJuntaHorario() {
		return juntaHorario;
	}

	/**
	 * @param juntaHorario the juntaHorario to set
	 */
	public void setJuntaHorario(String juntaHorario) {
		this.juntaHorario = juntaHorario;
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

}
