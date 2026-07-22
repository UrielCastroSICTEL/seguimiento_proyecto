/**
 * 
 */
package com.sictel.gestion.proyecto.business.dto;

import java.util.Date;

/**
 * 
 */
public class ItemSow {

	private Date itemFecha;
	private Long suministro;
	private Long implementa;
	private Long servicio;

	/**
	 * @return the itemFecha
	 */
	public Date getItemFecha() {
		return itemFecha;
	}

	/**
	 * @param itemFecha the itemFecha to set
	 */
	public void setItemFecha(Date itemFecha) {
		this.itemFecha = itemFecha;
	}

	/**
	 * @return the suministro
	 */
	public Long getSuministro() {
		return suministro;
	}

	/**
	 * @param suministro the suministro to set
	 */
	public void setSuministro(Long suministro) {
		this.suministro = suministro;
	}

	/**
	 * @return the implementa
	 */
	public Long getImplementa() {
		return implementa;
	}

	/**
	 * @param implementa the implementa to set
	 */
	public void setImplementa(Long implementa) {
		this.implementa = implementa;
	}

	/**
	 * @return the servicio
	 */
	public Long getServicio() {
		return servicio;
	}

	/**
	 * @param servicio the servicio to set
	 */
	public void setServicio(Long servicio) {
		this.servicio = servicio;
	}

}
