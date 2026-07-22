/**
 * 
 */
package com.sictel.gestion.proyecto.business.entitie;

import java.util.Date;
import java.util.List;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

/**
 * @author Uriel Castro ucastro@sictel.com
 *
 */
@Entity
@Table(name = "documento")
public class Documento {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "`documentoId`", columnDefinition = "UUID", updatable = false, nullable = false)
	private UUID documentoId;

	@Column(name = "`proyectoId`")
	private UUID proyectoId;

	@Column(name = "`documentoTipo`")
	private String documentoTipo;

	@Column(name = "`documentoFlu`")
	private String documentoFlu;

	@Column(name = "`documentoOrd`")
	private Short documentoOrd;

	@Column(name = "`documentoCrea`")
	private String documentoCrea;

	@Column(name = "`documentoFecha`", columnDefinition = "DATE")
	private Date documentoFecha;

	@Column(name = "`documentoFechaLong`")
	private Long documentoFechaLong;

	@Column(name = "`documentoFile`")
	private String documentoFile;

	@Column(name = "`documentoAct`")
	private Boolean documentoAct;

	@JoinColumn(name = "`proyectoId`", insertable = false, updatable = false)
	@OneToOne(fetch = FetchType.EAGER)
	private Proyecto proyecto;

	@JoinColumn(name = "`documentoCrea`", insertable = false, updatable = false)
	@OneToOne(fetch = FetchType.EAGER)
	private Empleado empleado;

	@JoinColumn(name = "`documentoId`", referencedColumnName = "`documentoId`", insertable = false, updatable = false)
	@OneToMany(fetch = FetchType.EAGER)
	List<Item> items;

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
	 * @return the proyectoId
	 */
	public UUID getProyectoId() {
		return proyectoId;
	}

	/**
	 * @param proyectoId the proyectoId to set
	 */
	public void setProyectoId(UUID proyectoId) {
		this.proyectoId = proyectoId;
	}

	/**
	 * @return the documentoTipo
	 */
	public String getDocumentoTipo() {
		return documentoTipo;
	}

	/**
	 * @param documentoTipo the documentoTipo to set
	 */
	public void setDocumentoTipo(String documentoTipo) {
		this.documentoTipo = documentoTipo;
	}

	/**
	 * @return the dicumentoFlu
	 */
	public String getDocumentoFlu() {
		return documentoFlu;
	}

	/**
	 * @param dicumentoFlu the dicumentoFlu to set
	 */
	public void setDocumentoFlu(String documentoFlu) {
		this.documentoFlu = documentoFlu;
	}

	/**
	 * @return the documentoOrd
	 */
	public Short getDocumentoOrd() {
		return documentoOrd;
	}

	/**
	 * @param documentoOrd the documentoOrd to set
	 */
	public void setDocumentoOrd(Short documentoOrd) {
		this.documentoOrd = documentoOrd;
	}

	/**
	 * @return the documentoCrea
	 */
	public String getDocumentoCrea() {
		return documentoCrea;
	}

	/**
	 * @param documentoCrea the documentoCrea to set
	 */
	public void setDocumentoCrea(String documentoCrea) {
		this.documentoCrea = documentoCrea;
	}

	/**
	 * @return the documentoFecha
	 */
	public Date getDocumentoFecha() {
		return documentoFecha;
	}

	/**
	 * @param documentoFecha the documentoFecha to set
	 */
	public void setDocumentoFecha(Date documentoFecha) {
		this.documentoFecha = documentoFecha;
	}

	/**
	 * @return the documentoFechaLong
	 */
	public Long getDocumentoFechaLong() {
		return documentoFechaLong;
	}

	/**
	 * @param documentoFechaLong the documentoFechaLong to set
	 */
	public void setDocumentoFechaLong(Long documentoFechaLong) {
		this.documentoFechaLong = documentoFechaLong;
	}

	/**
	 * @return the documentoFile
	 */
	public String getDocumentoFile() {
		return documentoFile;
	}

	/**
	 * @param documentoFile the documentoFile to set
	 */
	public void setDocumentoFile(String documentoFile) {
		this.documentoFile = documentoFile;
	}

	/**
	 * @return the documentoAct
	 */
	public Boolean getDocumentoAct() {
		return documentoAct;
	}

	/**
	 * @param documentoAct the documentoAct to set
	 */
	public void setDocumentoAct(Boolean documentoAct) {
		this.documentoAct = documentoAct;
	}

	/**
	 * @return the proyecto
	 */
	public Proyecto getProyecto() {
		return proyecto;
	}

	/**
	 * @param proyecto the proyecto to set
	 */
	public void setProyecto(Proyecto proyecto) {
		this.proyecto = proyecto;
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

	/**
	 * @return the items
	 */
	public List<Item> getItems() {
		return items;
	}

	/**
	 * @param items the items to set
	 */
	public void setItems(List<Item> items) {
		this.items = items;
	}

}
