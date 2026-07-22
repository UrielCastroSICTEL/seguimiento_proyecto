/**
 * 
 */
package com.sictel.gestion.proyecto.business.entitie;

import java.util.Date;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * @author Uriel Castro ucastro@sictel.com
 *
 */
@Entity
@Table(name = "item")
public class Item {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "`itemId`", columnDefinition = "UUID", updatable = false, nullable = false)
	private UUID itemId;

	@Column(name = "`documentoId`")
	private UUID documentoId;

	@Column(name = "`itemTipo`")
	private String itemTipo;

	@Column(name = "`item`")
	private String item;

	@Column(name = "`itemVal`")
	private Long itemVal;

	@Column(name = "`itemFecha`", columnDefinition = "DATE")
	private Date itemFecha;

	@Column(name = "`itemFechaLong`")
	private Long itemFechaLong;

	@Column(name = "`itemAct`")
	private Boolean itemAct;

	/**
	 * @return the itemId
	 */
	public UUID getItemId() {
		return itemId;
	}

	/**
	 * @param itemId the itemId to set
	 */
	public void setItemId(UUID itemId) {
		this.itemId = itemId;
	}

	/**
	 * @return the documentoId
	 */
	public UUID getDocumentoId() {
		return documentoId;
	}

	/**
	 * @param documentoId the documentoId to set
	 */
	public void setDocumentoId(UUID documentoId) {
		this.documentoId = documentoId;
	}

	/**
	 * @return the itemTipo
	 */
	public String getItemTipo() {
		return itemTipo;
	}

	/**
	 * @param itemTipo the itemTipo to set
	 */
	public void setItemTipo(String itemTipo) {
		this.itemTipo = itemTipo;
	}

	/**
	 * @return the item
	 */
	public String getItem() {
		return item;
	}

	/**
	 * @param item the item to set
	 */
	public void setItem(String item) {
		this.item = item;
	}

	/**
	 * @return the itemVal
	 */
	public Long getItemVal() {
		return itemVal;
	}

	/**
	 * @param itemVal the itemVal to set
	 */
	public void setItemVal(Long itemVal) {
		this.itemVal = itemVal;
	}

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
	 * @return the itemFechaLong
	 */
	public Long getItemFechaLong() {
		return itemFechaLong;
	}

	/**
	 * @param itemFechaLong the itemFechaLong to set
	 */
	public void setItemFechaLong(Long itemFechaLong) {
		this.itemFechaLong = itemFechaLong;
	}

	/**
	 * @return the itemAct
	 */
	public Boolean getItemAct() {
		return itemAct;
	}

	/**
	 * @param itemAct the itemAct to set
	 */
	public void setItemAct(Boolean itemAct) {
		this.itemAct = itemAct;
	}

}
